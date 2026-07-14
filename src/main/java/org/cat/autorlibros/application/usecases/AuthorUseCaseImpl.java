package org.cat.autorlibros.application.usecases;

import org.cat.autorlibros.application.ports.input.IAuthorUseCase;
import org.cat.autorlibros.application.ports.output.AuthorPort;
import org.cat.autorlibros.application.ports.output.BookPort;
import org.cat.autorlibros.domain.model.Author;
import org.cat.autorlibros.domain.model.Book;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AuthorUseCaseImpl implements IAuthorUseCase {

    private final AuthorPort authorPort;
    private final BookPort bookPort;

    public AuthorUseCaseImpl(AuthorPort authorPort, BookPort bookPort) {
        this.authorPort = authorPort;
        this.bookPort = bookPort;
    }

    @Override
    public Author create(Author author) {
        return authorPort.create(author);
    }

    @Override
    public List<Book> getBooksByAuthorNameAndYear(String name, Integer year) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El query param 'name' es obligatorio.");
        }

        if (year == null) {
            throw new IllegalArgumentException("El query param 'year' es obligatorio.");
        }

        return bookPort.findByAuthorNameAndYear(name, year);
    }
}