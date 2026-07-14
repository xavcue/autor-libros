package org.cat.autorlibros.application.usecases;

import org.cat.autorlibros.application.ports.input.IBookUseCase;
import org.cat.autorlibros.application.ports.output.AuthorPort;
import org.cat.autorlibros.application.ports.output.BookPort;
import org.cat.autorlibros.domain.model.Author;
import org.cat.autorlibros.domain.model.Book;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class BookUseCaseImpl implements IBookUseCase {

    private final BookPort bookPort;
    private final AuthorPort authorPort;

    public BookUseCaseImpl(BookPort bookPort, AuthorPort authorPort) {
        this.bookPort = bookPort;
        this.authorPort = authorPort;
    }

    @Override
    public Book create(Book book, UUID authorId) {
        if (authorId == null) {
            throw new IllegalArgumentException("El libro debe tener un autor.");
        }

        Author author = authorPort.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("El autor no existe."));

        book.setAuthor(author);

        return bookPort.create(book);
    }
}