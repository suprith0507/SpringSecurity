package com.example.SpringSecurity;

import com.example.SpringSecurity.entities.UserSession;
import com.example.SpringSecurity.repositories.UserSessionRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.Assertions.*;

import java.time.LocalDateTime;
/*
//@SpringBootTest  //loads entire application context. makes the testing heavy. needed only for integration testing not for unit testing
@DataJpaTest   //loads only the things related to DB
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestConfiguration.class)
@Testcontainers
public class UserSessionRepositoryTest {

    @Autowired
    UserSessionRepository userSessionRepository;

    private UserSession userSession;

    @BeforeEach
    public void spinupUserSession(){

         this.userSession =UserSession.builder().sessionId("s123").userName("suprith").deviceId("D123").refreshTokenHash("#$%^&*()qwde").expiryDate(LocalDateTime.now()).revoked(false).refreshTokenUsedCount(0L).build();
    }

    @Test
    public void testUserSession_with_valid_userSession(){

          //arrange or given
        userSessionRepository.save(this.userSession);

        //act or when
        System.out.println(userSessionRepository.findByUserName("suprith"));

        //assert or then
         assertThat(userSessionRepository.findByUserName("suprith")).isPresent();


    }
    @Test
    public void testUserSession_with_Invalid_userSession(){

        //arrange or given

       // userSessionRepository.save(this.userSession);
        System.out.println(userSessionRepository.findByUserName("suprith123"));

        assertThat(userSessionRepository.findByUserName("suprith123")).isNotPresent();


    }
}
*/