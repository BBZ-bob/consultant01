// ChatMemoryRepository.java
package com.example.consultant01.repository;

import com.example.consultant01.pojo.ChatMemoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ChatMemoryRepository extends JpaRepository<ChatMemoryEntity, Long> {
    Optional<ChatMemoryEntity> findByMemoryId(String memoryId);
    void deleteByMemoryId(String memoryId);
}
