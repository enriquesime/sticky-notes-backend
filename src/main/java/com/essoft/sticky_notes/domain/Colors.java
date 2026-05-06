package com.essoft.sticky_notes.domain;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Id;

/**
 * @author Enrique Sime
 */
@Embeddable
public class Colors {

    private String id;
    private String colorHeader;
    private String colorBody;
    private String colorText;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getColorHeader() {
        return colorHeader;
    }

    public void setColorHeader(String colorHeader) {
        this.colorHeader = colorHeader;
    }

    public String getColorText() {
        return colorText;
    }

    public void setColorText(String colorText) {
        this.colorText = colorText;
    }

    public String getColorBody() {
        return colorBody;
    }

    public void setColorBody(String colorBody) {
        this.colorBody = colorBody;
    }
}

