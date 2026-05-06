package com.essoft.sticky_notes.service;

import com.essoft.sticky_notes.Exceptions.ResourceNotFoundException;
import com.essoft.sticky_notes.domain.Note;
import com.essoft.sticky_notes.domain.request.NoteRequestDTO;
import com.essoft.sticky_notes.domain.request.UpdateColorsDTO;
import com.essoft.sticky_notes.domain.request.UpdatePositionDTO;
import com.essoft.sticky_notes.domain.response.NoteResponseDTO;
import com.essoft.sticky_notes.repository.NoteRepository;
import java.util.Optional;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


/**
 * @author Enrique Sime
 */
@Service
public class NoteService {

    private final NoteRepository noteRepository;
    private final ModelMapper modelMapper;

    public NoteService(NoteRepository noteRepository, ModelMapper modelMapper) {
        this.noteRepository = noteRepository;
        this.modelMapper = modelMapper;
    }

    public NoteResponseDTO addNote(NoteRequestDTO request) {

        Note newNote = modelMapper.map(request, Note.class);

        Note createdNote = noteRepository.save(newNote);

        NoteResponseDTO noteResponseDTO = modelMapper.map(createdNote, NoteResponseDTO.class);

        return noteResponseDTO;
    }

    public NoteResponseDTO getNote(Integer id) {

        return noteRepository.findById(id).map(note ->
                     modelMapper.map(note, NoteResponseDTO.class))
                        .orElseThrow(()->
                                new ResourceNotFoundException("Note not found"));
    }

    public Page<NoteResponseDTO> getAllNotes(Pageable pageable) {
        return noteRepository.findAll(pageable)
                .map(note -> modelMapper.map(note, NoteResponseDTO.class));
    }

    public NoteResponseDTO updateNote(Integer id, NoteRequestDTO noteRequestDTO){

        Note note = noteRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(" Note not found with id:"+id));

        note.setBody(noteRequestDTO.getBody());
        note.setColors(noteRequestDTO.getColors());
        note.setPosition(noteRequestDTO.getPosition());

        Note updatedNote = noteRepository.save(note);

        NoteResponseDTO noteResponseDTO = modelMapper.map(updatedNote, NoteResponseDTO.class);

        return noteResponseDTO;
    }

    public NoteResponseDTO updateColors(Integer id, UpdateColorsDTO colorsRequestDTO){

        Note note = noteRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(" Note not found with id:"+id));


        note.setColors(colorsRequestDTO.getColors());

        Note updatedNote = noteRepository.save(note);

        NoteResponseDTO noteResponseDTO = modelMapper.map(updatedNote, NoteResponseDTO.class);

        return noteResponseDTO;
    }

    public NoteResponseDTO updatePosition(Integer id, UpdatePositionDTO updatePositionDTO){

        Note note = noteRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(" Note not found with id:"+id));


        note.setPosition(updatePositionDTO.getPosition());

        Note updatedNote = noteRepository.save(note);

        NoteResponseDTO noteResponseDTO = modelMapper.map(updatedNote, NoteResponseDTO.class);

        return noteResponseDTO;
    }

    public boolean deleteNote(Integer id) {

        if(!noteRepository.findById(id).isPresent()){
         return false;
        }
        noteRepository.deleteById(id);
        return true;
    }
}

