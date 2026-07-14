package org.cat.autorlibros.infrastructure.adapters.output.mapper;

import org.cat.autorlibros.domain.model.Author;
import org.cat.autorlibros.domain.model.Book;
import org.cat.autorlibros.infrastructure.adapters.output.AuthorEntity;
import org.cat.autorlibros.infrastructure.adapters.output.BookEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BookEntityMapper {

    BookEntityMapper INSTANCE = Mappers.getMapper(BookEntityMapper.class);

    BookEntity toBookEntity(Book book);

    Book toBook(BookEntity bookEntity);

    @Mapping(target = "books", ignore = true)
    AuthorEntity toAuthorEntity(Author author);

    Author toAuthor(AuthorEntity authorEntity);
}