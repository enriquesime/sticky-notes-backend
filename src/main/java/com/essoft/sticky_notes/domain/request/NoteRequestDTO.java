package com.essoft.sticky_notes.domain.request;

import com.essoft.sticky_notes.domain.Colors;
import com.essoft.sticky_notes.domain.Position;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * @author Enrique Sime
 */
public class NoteRequestDTO {
    @NotBlank(message = "Body cannot be empty")
    @Size(max = 5000, message = "Body cannot exceed 5000 characters")
    private String body;
    @Valid
    @NotNull
    private Colors colors;
    @Valid
    @NotNull
    private Position position;

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public Colors getColors() {
        return colors;
    }

    public void setColors(Colors colors) {
        this.colors = colors;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}

