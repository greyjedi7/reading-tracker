package com.karthik.readingtracker.service;

import com.karthik.readingtracker.domain.Author;
import com.karthik.readingtracker.domain.Book;
import com.karthik.readingtracker.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorService {

	private final AuthorRepository authorRepository;

	public AuthorService(AuthorRepository authorRepository) {
		this.authorRepository = authorRepository;
	}

	@Transactional(readOnly = true)
	public void printAuthorBookCounts() {
		for (Author author : authorRepository.findAll()) {
			System.out.println(author.getName() + " has " + author.getBooks().size() + " books");
		}
	}
}
