package com.essoft.sticky_notes.domain;

import jakarta.persistence.Embeddable;

/**
 * @author Enrique Sime
 */
@Embeddable
public class Position {
    private Integer x;
    private Integer y;

    public Position(){}
    public Integer getX() {
        return x;
    }

    public void setX(Integer x) {
        this.x = x;
    }

    public Integer getY() {
        return y;
    }

    public void setY(Integer y) {
        this.y = y;
    }
}

