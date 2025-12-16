package com.example.consultant01.aiservice;


import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

//只有AiService也为自动装配
@AiService(    //AiService的声明式使用
        wiringMode = AiServiceWiringMode.EXPLICIT,   //手动配置

        // wiringMode = AiServiceWiringMode.AUTO  自动配置

        chatModel = "openAiChatModel",   //指定模型
        streamingChatModel = "openAiStreamingChatModel",

        //chatMemory = "chatMemory",   //配置会话记忆对象(配置类中的方法名)

        chatMemoryProvider = "chatMemoryProvider" ,//配置会话记忆提供者对象(配置类中的方法名)
        contentRetriever = "contentRetriever"      //配置向量数据库检索对象


)
public interface ConsultantService {

    @SystemMessage(fromResource = "system.txt")
    public Flux<String> chat(@MemoryId String memoryId, @UserMessage String message);

}
