package com.example.meetingsummarizer.controller;

import com.example.meetingsummarizer.model.AudioFile;
import com.example.meetingsummarizer.service.AudioFileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/api/audio")
@CrossOrigin(origins = "http://localhost:5173/") // allow React frontend
public class AudioFileController {

    private final AudioFileService service;

    public AudioFileController(AudioFileService service) {
        this.service = service;
    }

    // Upload audio file
    @PostMapping("/upload")
    public ResponseEntity<AudioFile> uploadFile(@RequestParam("file") MultipartFile file) throws Exception {
        return ResponseEntity.ok(service.saveFile(file));
    }

    // Transcribe audio using Whisper
    @PostMapping("/{id}/transcribe")
    public ResponseEntity<AudioFile> transcribe(@PathVariable Long id) {
        return ResponseEntity.ok(service.transcribe(id));
    }

    // Summarize transcript using HuggingFace
    @PostMapping("/{id}/summarize")
    public ResponseEntity<AudioFile> summarize(@PathVariable Long id) {
        return ResponseEntity.ok(service.summarize(id));
    }

    // Get audio file record (with transcript + summary)
    @GetMapping("/{id}")
    public ResponseEntity<AudioFile> getFile(@PathVariable Long id) {
        return ResponseEntity.ok(service.getFile(id));
    }
}
