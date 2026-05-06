package com.essoft.sticky_notes.domain.request;

import com.essoft.sticky_notes.domain.Position;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/**
 * @author Enrique Sime
 */
public class UpdatePositionDTO {
    @Valid
    @NotNull(message = "Position are required")
    private Position position;

    public @Valid @NotNull(message = "Position are required") Position getPosition() {
        return position;
    }

    public void setPosition(
            @Valid @NotNull(message = "Position are required") Position position) {
        this.position = position;
    }
}

