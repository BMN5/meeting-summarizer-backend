package com.example.meetingsummarizer.repository;

import com.example.meetingsummarizer.model.AudioFile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AudioFileRepository extends JpaRepository<AudioFile, Long> {}
