package com.example.meetingsummarizer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MeetingsummarizerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MeetingsummarizerApplication.class, args);
		System.out.println("Meeting Summarizer Backend is running on http://localhost:8080");
	}
}
