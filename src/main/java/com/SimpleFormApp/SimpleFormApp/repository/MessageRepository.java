package com.SimpleFormApp.SimpleFormApp.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.SimpleFormApp.SimpleFormApp.entity.UserMessage;

public interface MessageRepository extends JpaRepository<UserMessage, Long> {
}
