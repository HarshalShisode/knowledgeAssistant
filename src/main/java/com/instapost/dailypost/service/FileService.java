package com.instapost.dailypost.service;

import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class FileService {

    @Autowired
    private AiService aiService;

    private String lastUploadedContent;

    public String extractContent(MultipartFile file) throws IOException, TikaException {
        Tika tika=new Tika();
        String content=tika.parseToString(file.getInputStream());
        lastUploadedContent=content;
        return content;
    }

    public String summariseDocument(String content) {
        return aiService.responseFromModel("Summarize this document in 5 bullet points:\n" + content);
    }

    public String askQuestion(String question) {
        if(lastUploadedContent==null){
            return "No document uploaded yet please upload";
        }
        return aiService.responseFromModel("Based on this document:\n" + lastUploadedContent +
                "\nAnswer the following question: " + question);
    }
}
