package org.cat.autorlibros.infrastructure.adapters.output;

import org.cat.autorlibros.application.ports.output.AuthorPort;
import org.cat.autorlibros.domain.model.Author;
import org.cat.autorlibros.infrastructure.adapters.output.mapper.AuthorEntityMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class AuthorAdapter implements AuthorPort {

    private final AuthorEntityRepository repository;

    public AuthorAdapter(AuthorEntityRepository repository) {
        this.repository = repository;
    }

    @Override
    public Author create(Author author) {
        AuthorEntity authorEntity = repository.save(
                AuthorEntityMapper.INSTANCE.toAuthorEntity(author)
        );

        return AuthorEntityMapper.INSTANCE.toAuthor(authorEntity);
    }

    @Override
    public Optional<Author> findById(UUID authorId) {
        return repository.findById(authorId)
                .map(AuthorEntityMapper.INSTANCE::toAuthor);
    }
}