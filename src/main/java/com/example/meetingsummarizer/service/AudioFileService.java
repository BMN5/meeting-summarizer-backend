package com.example.meetingsummarizer.service;

import com.example.meetingsummarizer.model.AudioFile;
import com.example.meetingsummarizer.repository.AudioFileRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;

@Service
public class AudioFileService {

    private final AudioFileRepository repository;

    public AudioFileService(AudioFileRepository repository) {
        this.repository = repository;
    }

    // Save uploaded audio
    public AudioFile saveFile(MultipartFile file) {
        AudioFile audioFile = new AudioFile();
        // Sanitize file name
        String safeFileName = file.getOriginalFilename().replaceAll("[^a-zA-Z0-9\\.\\-_]", "_");
        audioFile.setFileName(safeFileName);

        String tempDir = System.getProperty("java.io.tmpdir");
        File dest = new File(tempDir + File.separator + safeFileName);

        try {
            file.transferTo(dest);
            System.out.println("Saved audio to: " + dest.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to save audio: " + e.getMessage());
        }

        return repository.save(audioFile);
    }

    // Transcribe audio
    public AudioFile transcribe(Long id) {
        AudioFile file = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found"));

        String tempDir = System.getProperty("java.io.tmpdir");
        File audio = new File(tempDir + File.separator + file.getFileName());

        try {
            // Full path to python executable (Windows)
            String pythonPath = "python"; // or full path like C:\\Python310\\python.exe
            ProcessBuilder pb = new ProcessBuilder(pythonPath, "transcribe.py", audio.getAbsolutePath());
            pb.redirectErrorStream(true);
            Process process = pb.start();

            String transcript = new String(process.getInputStream().readAllBytes());
            int exitCode = process.waitFor();
            if (exitCode != 0) {
                file.setTranscript("Transcription failed: Python exited with code " + exitCode);
            } else {
                file.setTranscript(transcript.trim());
            }
            System.out.println("Transcript: " + file.getTranscript());

        } catch (Exception e) {
            e.printStackTrace();
            file.setTranscript("Transcription failed: " + e.getMessage());
        }

        return repository.save(file);
    }

    // Summarize transcript
    public AudioFile summarize(Long id) {
        AudioFile file = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found"));

        String transcript = file.getTranscript();
        if (transcript == null || transcript.isEmpty()) {
            file.setSummary("Transcript not available.");
            return repository.save(file);
        }

        try {
            String tempDir = System.getProperty("java.io.tmpdir");
            File transcriptFile = new File(tempDir + File.separator + "transcript_" + id + ".txt");

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(transcriptFile))) {
                writer.write(transcript);
            }

            String pythonPath = "python"; // or full path
            ProcessBuilder pb = new ProcessBuilder(pythonPath, "summarize.py", transcriptFile.getAbsolutePath());
            pb.redirectErrorStream(true);
            Process process = pb.start();

            String summary = new String(process.getInputStream().readAllBytes());
            int exitCode = process.waitFor();
            if (exitCode != 0) {
                file.setSummary("Summarization failed: Python exited with code " + exitCode);
            } else {
                file.setSummary(summary.trim());
            }
            System.out.println("Summary: " + file.getSummary());

        } catch (Exception e) {
            e.printStackTrace();
            file.setSummary("Summarization failed: " + e.getMessage());
        }

        return repository.save(file);
    }

    public AudioFile getFile(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found"));
    }
}
