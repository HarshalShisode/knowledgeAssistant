package com.instapost.dailypost.controller;

import com.instapost.dailypost.service.FileService;
import org.apache.tika.exception.TikaException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/doc")
public class MainController {

    @Autowired
    private FileService fileService;

    @PostMapping("/sumarise")
    public ResponseEntity<?> uploadDocument(@RequestParam ("file")MultipartFile file) throws IOException, TikaException {
        String content = fileService.extractContent(file);
        String response = fileService.summariseDocument(content);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/ask")
    public ResponseEntity<?> aksQuestions(@RequestParam String question){
        String answer = fileService.askQuestion(question);
        return new ResponseEntity<>(answer,HttpStatus.OK);
    }

}
