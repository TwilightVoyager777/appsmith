package com.appsmith.server.dtos;

import com.appsmith.external.views.Views;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * Request body for replacing the full set of user-defined tags on an application.
 * A {@code null} or empty list clears all tags.
 */
@Getter
@Setter
@NoArgsConstructor
public class UpdateApplicationTagsDTO {

    @JsonView(Views.Public.class)
    List<String> tags;
}
