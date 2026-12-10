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
import personal.backend_training.exceptions.*;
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
    User uFuture;
    User uNotFrench;
    User uBoth;
    User uWrongPhone;

    /// Recreate the users before each test
    /// A bit useless for this small project but useful
    /// if we expand it to be able to modify users
    @BeforeEach
    void beforeEach() {
        u1 = TestUsers.testUser1();
        u2 = TestUsers.testUser2();
        u3 = TestUsers.testUser3();
        uTooYoung = TestUsers.testUserTooYoung();
        uFuture = TestUsers.testUserFuture();
        uNotFrench = TestUsers.testUserNotFrench();
        uBoth = TestUsers.testUserForeignYoung();
        uWrongPhone = TestUsers.testUserWrongPhone();
    }

    /// Here we test registerUser by simply adding a user and
    /// verifying it is correctly saved by the database
    @Test
    void registerUserTest() {
        service.registerUser(u1);
        service.registerUser(u2);

        verify(repository, times(1)).save(u1);
        verify(repository, times(1)).save(u2);
        verify(repository, times(0)).save(u3);
    }

    /// verifying it is correctly saved by the database
    @Test
    void registerUserDuplicateTest() {
        when(repository.findByUsername(u1.getUsername())).thenReturn(null);

        service.registerUser(u1);

        when(repository.findByUsername(u3.getUsername())).thenReturn(null);

        service.registerUser(u3);

        when(repository.findByUsername(u3.getUsername())).thenReturn(u3);

        assertThrows(DuplicateUsernameException.class, () -> service.registerUser(u3));

        verify(repository, times(1)).save(u1);
        verify(repository, times(1)).save(u3);
    }

    /// Testing registerUser for birthdate checks
    @Test
    void registerUserBirthdateTest() {
        assertThrows(InvalidBirthdateException.class, () -> service.registerUser(uTooYoung));
        assertThrows(InvalidBirthdateException.class, () -> service.registerUser(uFuture));
        assertThrows(InvalidBirthdateException.class, () -> service.registerUser(uBoth));
        verify(repository, times(0)).save(any());
    }

    /// Testing registerUser for country check
    @Test
    void registerUserCountryTest() {
        assertThrows(InvalidCountryException.class, () -> service.registerUser(uNotFrench));

        // Birthdate checks before country check so this check doesn't execute
        // assertThrows(InvalidCountryException.class, () -> service.registerUser(uBoth));

        verify(repository, times(0)).save(any());

        // additional checks for country syntax, not needed normally needed
        // because already covered by previous tests but just in case the
        // test users countries are modified for some reason
        service.registerUser(new User("test1", LocalDate.of(1999,1,1), "fr"));
        service.registerUser(new User("test2", LocalDate.of(1999,1,1), "france"));
        service.registerUser(new User("test3", LocalDate.of(1999,1,1), "Fr"));
        service.registerUser(new User("test4", LocalDate.of(1999,1,1), "France"));

        verify(repository, times(4)).save(any());

    }

    /// Testing registerUser for country check
    @Test
    void registerUserPhoneTest() {
        assertThrows(InvalidPhoneNumberException.class, () -> service.registerUser(uWrongPhone));

        verify(repository, times(0)).save(any());

        // additional checks for country syntax, not needed normally needed
        // because already covered by previous tests but just in case the
        // test users countries are modified for some reason
        service.registerUser(new User("test1", LocalDate.of(1999,1,1), "fr", null, "+33 5 06 07 08 09"));
        service.registerUser(new User("test2", LocalDate.of(1999,1,1), "fr", null, "+33 506070809"));
        service.registerUser(new User("test3", LocalDate.of(1999,1,1), "fr", null, "0506070809"));
        service.registerUser(new User("test4", LocalDate.of(1999,1,1), "fr", null, "05 06 07 08 09"));

        verify(repository, times(4)).save(any());

    }

    /// Quick test for get User by username
    @Test
    void getUserByUsernameTest() {
        when(repository.findByUsername(u1.getUsername())).thenReturn(u1);

        assertEquals(u1, service.getUserByUsername(u1.getUsername()));

        when(repository.findByUsername(u2.getUsername())).thenReturn(null);

        assertThrows(UserNotFoundException.class, () -> service.getUserByUsername(u2.getUsername()));
    }
}