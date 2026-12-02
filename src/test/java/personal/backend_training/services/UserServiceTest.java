package personal.backend_training.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import personal.backend_training.entities.User;
import personal.backend_training.repositories.UserRepository;
import personal.backend_training.utils.TestUsers;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    UserRepository repository;

    @InjectMocks
    UserService service;

    User u1;
    User u2;
    User u3;
    User uTooYoung;
    User uNotFrench;
    User uBoth;

    /// Recreate the users before each test
    /// A bit useless for this small project but useful
    /// if we expand it to be able to modify users
    @BeforeEach
    void beforeEach() {
        u1 = TestUsers.testUser1();
        u2 = TestUsers.testUser2();
        u3 = TestUsers.testUser3();
        uTooYoung = TestUsers.testUserTooYoung();
        uNotFrench = TestUsers.testUserNotFrench();
        uBoth = TestUsers.testUserForeignYoung();
    }

    /// Here we test registerUser by simply adding a user and
    /// verifying it is correctly saved by the database
    @Test
    void registerUserTest() {
        service.registerUser(u1);

        verify(repository, times(1)).save(u1);
        verify(repository, times(0)).save(u2);
    }
}