package com.instapost.dailypost.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    @Autowired
    private ChatClient chatClient;

    public String responseFromModel(String prompt){
        return chatClient.prompt(prompt).call().content();
    }
}
