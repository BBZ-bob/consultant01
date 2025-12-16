package com.example.consultant01.repository;

import com.example.consultant01.pojo.ChatMemoryEntity;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.ChatMessageDeserializer;
import dev.langchain4j.data.message.ChatMessageSerializer;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class MySQLChatMemoryStore implements ChatMemoryStore {

    @Autowired
    private ChatMemoryRepository chatMemoryRepository;

    @Override
    public List<ChatMessage> getMessages(Object memoryId) {
        // 获取会话信息
        return chatMemoryRepository.findByMemoryId(memoryId.toString())
                .map(entity -> ChatMessageDeserializer.messagesFromJson(entity.getChatContent()))
                .orElse(new ArrayList<>());
    }

    @Override
    public void updateMessages(Object memoryId, List<ChatMessage> messages) {
        // 把List<ChatMessage>数据转化为JSON数据
        String json = ChatMessageSerializer.messagesToJson(messages);

        // 查找现有记录或创建新记录
        ChatMemoryEntity entity = chatMemoryRepository.findByMemoryId(memoryId.toString())
                .orElse(new ChatMemoryEntity(memoryId.toString(), json));

        // 更新内容
        entity.setChatContent(json);

        // 保存到数据库
        chatMemoryRepository.save(entity);
    }

    @Override
    public void deleteMessages(Object memoryId) {
        chatMemoryRepository.deleteByMemoryId(memoryId.toString());
    }
}

