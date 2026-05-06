package com.essoft.sticky_notes.repository;

import com.essoft.sticky_notes.domain.Note;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Enrique Sime
 */
public interface NoteRepository extends JpaRepository <Note, Integer>{

}

