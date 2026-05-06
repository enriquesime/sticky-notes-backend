package com.essoft.sticky_notes.controller;

import com.essoft.sticky_notes.domain.request.NoteRequestDTO;
import com.essoft.sticky_notes.domain.request.UpdateColorsDTO;
import com.essoft.sticky_notes.domain.request.UpdatePositionDTO;
import com.essoft.sticky_notes.domain.response.NoteResponseDTO;
import com.essoft.sticky_notes.service.NoteService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

/**
 * @author Enrique Sime
 */
@RestController
@CrossOrigin(
        origins = "http://localhost:5173",
        methods = {
                RequestMethod.GET,
                RequestMethod.POST,
                RequestMethod.PUT,
                RequestMethod.PATCH,
                RequestMethod.DELETE,
                RequestMethod.OPTIONS
        },
        allowedHeaders = "*",
        allowCredentials = "true"
)
@RequestMapping("api/v1/notes")
public class NoteController {
    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }
    @GetMapping("/{id}")
    public ResponseEntity<NoteResponseDTO> getNote(@PathVariable Integer id){
        return ResponseEntity.ok(noteService.getNote(id));
    }

    @GetMapping("/all")
    public ResponseEntity<Page<NoteResponseDTO>> getAllNotes(Pageable pageable) {
        return ResponseEntity.ok(noteService.getAllNotes(pageable));
    }

    @PostMapping("")
    public ResponseEntity<NoteResponseDTO> create(@RequestBody @Validated NoteRequestDTO requestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(noteService.addNote(requestDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoteResponseDTO> update(@PathVariable Integer id, @RequestBody @Valid NoteRequestDTO noteRequestDTO){
        return new ResponseEntity<>(noteService.updateNote(id, noteRequestDTO),HttpStatus.OK);
    }

    @PatchMapping("/{id}/colors")
    public ResponseEntity<NoteResponseDTO> updateColors(@PathVariable Integer id, @RequestBody @Valid UpdateColorsDTO colorsRequestDTO){
        return new ResponseEntity<>(noteService.updateColors(id, colorsRequestDTO),HttpStatus.OK);
    }

    @PatchMapping("/{id}/position")
    public ResponseEntity<NoteResponseDTO> updatePosition(@PathVariable Integer id, @RequestBody @Valid UpdatePositionDTO updatePositionDTO){
        return new ResponseEntity<>(noteService.updatePosition(id, updatePositionDTO),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Integer id){
        if(!noteService.deleteNote(id)){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}

