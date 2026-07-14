package org.cat.autorlibros.application.ports.output;

import org.cat.autorlibros.domain.model.Book;

import java.util.List;

public interface BookPort {

    Book create(Book book);

    List<Book> findByAuthorNameAndYear(String name, Integer year);
}