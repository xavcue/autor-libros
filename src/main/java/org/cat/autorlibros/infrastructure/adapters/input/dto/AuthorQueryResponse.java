package org.cat.autorlibros.infrastructure.adapters.input.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthorQueryResponse {

    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
}