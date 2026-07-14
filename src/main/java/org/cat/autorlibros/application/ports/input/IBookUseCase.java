package org.cat.autorlibros.application.ports.input;

import org.cat.autorlibros.domain.model.Book;

import java.util.UUID;

public interface IBookUseCase {

    Book create(Book book, UUID authorId);
}