package com.karthik.readingtracker.repository;

import com.karthik.readingtracker.domain.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
