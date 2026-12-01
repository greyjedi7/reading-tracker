package com.karthik.readingtracker.config;

import com.karthik.readingtracker.domain.Author;
import com.karthik.readingtracker.domain.Book;
import com.karthik.readingtracker.repository.AuthorRepository;
import com.karthik.readingtracker.service.AuthorService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

	@Bean
	CommandLineRunner seedAuthors(AuthorRepository authorRepository, AuthorService authorService) {
		return args -> {
			if (authorRepository.count() == 0) {
				List<Author> authors = new ArrayList<>();
				for (int authorNumber = 1; authorNumber <= 50; authorNumber++) {
					Author author = new Author("Author " + authorNumber);
					for (int bookNumber = 1; bookNumber <= 3; bookNumber++) {
						author.addBook(new Book("Book " + authorNumber + "-" + bookNumber));
					}
					authors.add(author);
				}
				authorRepository.saveAll(authors);
			}

			authorService.printAuthorBookCounts();
		};
	}
}
