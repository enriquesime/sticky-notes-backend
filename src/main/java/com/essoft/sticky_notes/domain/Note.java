package com.essoft.sticky_notes.domain;

import java.io.Serializable;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * @author Enrique Sime
 */

@Entity
@Table(name = "notes")
public class Note implements Serializable {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  @Column(insertable=false, updatable=false)
  private Integer id;
  @Column(columnDefinition = "TEXT")
  private String body;

  @Embedded
  @AttributeOverrides({
          @AttributeOverride(name = "id", column = @Column(name = "color_id"))
  })
  private Colors colors;

  @Embedded
  private Position position;

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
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

  public String getBody() {
    return body;
  }

  public void setBody(String body) {
    this.body = body;
  }
}

