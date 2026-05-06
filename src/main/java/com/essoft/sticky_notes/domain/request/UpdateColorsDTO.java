package com.essoft.sticky_notes.domain.request;

import com.essoft.sticky_notes.domain.Colors;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/**
 * @author Enrique Sime
 */
public class UpdateColorsDTO {
    @Valid
    @NotNull(message = "Colors are required")
    private Colors colors;

    public @Valid @NotNull(message = "Colors are required") Colors getColors() {
        return colors;
    }

    public void setColors(
            @Valid @NotNull(message = "Colors are required") Colors colors) {
        this.colors = colors;
    }
}

