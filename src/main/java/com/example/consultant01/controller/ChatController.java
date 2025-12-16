package com.example.consultant01.controller;

import com.example.consultant01.aiservice.ConsultantService;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;


@RestController
public class ChatController {

    @Autowired
    private ConsultantService consultantService;
                                      //指定网页端编码类型
    @RequestMapping(value = "/chat",produces = "text/html;charset=utf-8")
    public Flux<String> chat(String memoryId , String message) {
        Flux<String> result = consultantService.chat(memoryId , message);
        return result;
    }
}

