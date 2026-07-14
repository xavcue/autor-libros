package org.cat.autorlibros.domain.service;

import org.cat.autorlibros.domain.model.Book;

import java.util.List;

public class BookService {

    public List<Book> filterByAuthorNameAndYear(List<Book> books, String name, Integer year) {
        return books.stream()
                .filter(book -> book.getPublicationYear().equals(year))
                .filter(book ->
                        book.getAuthor().getFirstName().equalsIgnoreCase(name)
                                || book.getAuthor().getLastName().equalsIgnoreCase(name)
                                || book.getAuthor().getFullName().equalsIgnoreCase(name)
                )
                .toList();
    }
}