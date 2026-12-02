package com.example.SpringSecurity.repositories;

import com.example.SpringSecurity.entities.UserSession;
import org.hibernate.Session;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserSessionRepository extends JpaRepository<UserSession, Long> {
    Optional<UserSession> findBySessionId(String sessionId);

    Optional<UserSession> findByUserName(String userName);
}