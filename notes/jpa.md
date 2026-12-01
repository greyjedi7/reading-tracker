# JPA notes

Format per question: my first answer → correct answer → **my own words** (fill before committing).

---

## Q1. Why does `addBook()` call `book.setAuthor(this)`?

**First answer (1 Dec):** "Circular dependency… book list is a foreign key." — 4/10

**Correct answer:**
- Author↔Book is a **bidirectional association**, not a circular dependency.
- `Book` is the **owning side**: the `book` table has the `author_id` column (`@ManyToOne`).
- `Author.books` is the **inverse side** (`mappedBy = "author"`). It has no column.
- Hibernate writes the foreign key **only from the owning side**. If you only call `books.add(book)`, `book.author` stays `null`, so the book is saved with `author_id = NULL`.
- The helper keeps both sides in sync in memory and in the database.

**My own words:**
>

---

## Q2. What do `cascade = CascadeType.ALL` and `orphanRemoval = true` do?

**First answer (1 Dec):** cascade roughly right; orphanRemoval backwards ("deletes the parent"). — 3/10

**Correct answer:**
- `cascade = ALL`: operations on the Author (persist, merge, remove, refresh, detach) are also applied to its Books. That's why `authorRepository.saveAll(authors)` inserted all 150 books without a `BookRepository`. Deleting an Author deletes its Books.
- `orphanRemoval = true`: removing a Book from the collection (`author.getBooks().remove(book)`) **deletes that Book** from the database. It deletes the **child**, never the parent.
- Difference: cascade REMOVE fires when the *parent* is deleted. orphanRemoval fires when the *link* is broken.

**My own words:**
>

---

## Q3. Why are the no-argument constructors `protected`?

**First answer (1 Dec):** didn't know. — 0/10

**Correct answer:**
- The JPA spec requires a no-argument constructor. Hibernate creates entities by reflection when loading rows, and lazy **proxies** are subclasses of the entity.
- It must be `public` or `protected` (not `private`, so proxy subclasses can call it).
- `protected` lets Hibernate use it while stopping application code from creating an invalid, empty `Author`. Callers must use `new Author(name)`.

**My own words:**
>

---

## Q4. Why set `fetch = FetchType.LAZY` explicitly on `@ManyToOne`?

**First answer (1 Dec):** didn't know (taught 24 Nov). — 0/10

**Correct answer:**
- JPA defaults: **To-One = EAGER** (`@ManyToOne`, `@OneToOne`), **To-Many = LAZY** (`@OneToMany`, `@ManyToMany`).
- Without `LAZY`, every Book load also loads its Author. Loading a list of books by query → 1 query for books + up to N queries for authors: a hidden N+1 in the other direction.
- EAGER can't be switched off per query; LAZY can be overridden per query with `JOIN FETCH` / `@EntityGraph`. So: map everything LAZY, fetch what each use case needs.

**My own words:**
>

---

## Observations from the run (1 Dec)

- **N+1 reproduced: 51 queries** for `findAll()` + `getBooks().size()` on 50 authors: 1 `select … from author` + 50 `select … from book where author_id=?`.
- 200 single-row inserts (50 authors + 150 books). **Open question — answer before Sun 6 Dec:** why doesn't Hibernate batch these inserts with `GenerationType.IDENTITY`?
- Startup warning: `spring.jpa.open-in-view is enabled by default`. Open-session-in-view keeps the session (and a DB connection) open for the whole web request, so lazy loading silently works in controllers and N+1 stays hidden. Plan: set `spring.jpa.open-in-view=false`.

## Next
- Fix N+1 with `@Query("… join fetch …")`. **Predicted query count:** ___ (write before running)
- Then `@EntityGraph`, then a test that fails if the query count goes above 1.
