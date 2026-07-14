package org.cat.autorlibros.infrastructure.adapters.input.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthorRequest {

    private String firstName;
    private String lastName;
    private String email;
}
