package com.essoft.sticky_notes.domain.response;

import com.essoft.sticky_notes.domain.Colors;
import com.essoft.sticky_notes.domain.Position;

/**
 * @author Enrique Sime
 */
public class NoteResponseDTO {
  private Integer id;
  private String body;
  private Colors colors;
  private Position position;

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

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

