package org.cat.autorlibros.infrastructure.adapters.input.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookResponse {

    private UUID id;
    private String title;
    private Integer publicationYear;
    private AuthorQueryResponse author;
}