package org.cat.autorlibros.application.ports.input;

import org.cat.autorlibros.domain.model.Author;
import org.cat.autorlibros.domain.model.Book;

import java.util.List;

public interface IAuthorUseCase {

    Author create(Author author);

    List<Book> getBooksByAuthorNameAndYear(String name, Integer year);
}