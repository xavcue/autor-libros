package org.cat.autorlibros.application.ports.output;

import org.cat.autorlibros.domain.model.Author;

import java.util.Optional;
import java.util.UUID;

public interface AuthorPort {

    Author create(Author author);

    Optional<Author> findById(UUID authorId);
}