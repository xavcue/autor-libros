package org.cat.autorlibros.infrastructure.adapters.input.mapper;

import org.cat.autorlibros.domain.model.Author;
import org.cat.autorlibros.domain.model.Book;
import org.cat.autorlibros.infrastructure.adapters.input.dto.AuthorQueryResponse;
import org.cat.autorlibros.infrastructure.adapters.input.dto.BookRequest;
import org.cat.autorlibros.infrastructure.adapters.input.dto.BookResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BookRequestMapper {

    BookRequestMapper INSTANCE = Mappers.getMapper(BookRequestMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    Book toBook(BookRequest bookRequest);

    BookResponse toBookResponse(Book book);

    AuthorQueryResponse toAuthorQueryResponse(Author author);
}