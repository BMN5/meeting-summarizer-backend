package com.example.meetingsummarizer.model;

import jakarta.persistence.*;

@Entity
@Table(name = "audio_files") // ✅ good practice to name the table explicitly
public class AudioFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) // ✅ enforce that fileName must exist
    private String fileName;

    @Lob
    @Column(columnDefinition = "LONGTEXT") // ✅ ensures large transcripts fit
    private String transcript;

    @Lob
    @Column(columnDefinition = "LONGTEXT") // ✅ ensures large summaries fit
    private String summary;

    // ===== Constructors =====
    public AudioFile() {}

    public AudioFile(String fileName) {
        this.fileName = fileName;
    }

    public AudioFile(String fileName, String transcript, String summary) {
        this.fileName = fileName;
        this.transcript = transcript;
        this.summary = summary;
    }

    // ===== Getters and Setters =====
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getTranscript() {
        return transcript;
    }

    public void setTranscript(String transcript) {
        this.transcript = transcript;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    // ===== Convenience methods =====
    public boolean hasTranscript() {
        return transcript != null && !transcript.isBlank();
    }

    public boolean hasSummary() {
        return summary != null && !summary.isBlank();
    }
}
