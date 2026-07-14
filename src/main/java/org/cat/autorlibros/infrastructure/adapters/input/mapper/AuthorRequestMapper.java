package org.cat.autorlibros.infrastructure.adapters.input.mapper;

import org.cat.autorlibros.domain.model.Author;
import org.cat.autorlibros.infrastructure.adapters.input.dto.AuthorRequest;
import org.cat.autorlibros.infrastructure.adapters.input.dto.AuthorResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthorRequestMapper {

    AuthorRequestMapper INSTANCE = Mappers.getMapper(AuthorRequestMapper.class);

    @Mapping(target = "id", ignore = true)
    Author toAuthor(AuthorRequest authorRequest);

    AuthorResponse toAuthorResponse(Author author);
}
