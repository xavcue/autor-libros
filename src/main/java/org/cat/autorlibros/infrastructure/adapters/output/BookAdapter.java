package org.cat.autorlibros.infrastructure.adapters.output;

import org.cat.autorlibros.application.ports.output.BookPort;
import org.cat.autorlibros.domain.model.Book;
import org.cat.autorlibros.infrastructure.adapters.output.mapper.BookEntityMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BookAdapter implements BookPort {

    private final BookEntityRepository repository;

    public BookAdapter(BookEntityRepository repository) {
        this.repository = repository;
    }

    @Override
    public Book create(Book book) {
        BookEntity bookEntity = repository.save(
                BookEntityMapper.INSTANCE.toBookEntity(book)
        );

        return BookEntityMapper.INSTANCE.toBook(bookEntity);
    }

    @Override
    public List<Book> findByAuthorNameAndYear(String name, Integer year) {
        return repository.findByAuthorNameAndYear(name, year)
                .stream()
                .map(BookEntityMapper.INSTANCE::toBook)
                .toList();
    }
}