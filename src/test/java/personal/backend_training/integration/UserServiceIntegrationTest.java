package personal.backend_training.integration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import personal.backend_training.entities.User;
import personal.backend_training.exceptions.*;
import personal.backend_training.repositories.UserRepository;
import personal.backend_training.services.UserService;
import personal.backend_training.utils.TestUsers;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@SpringBootTest
class UserServiceIntegrationTest {
    @Autowired
    UserService service;

    @Autowired
    UserRepository repository;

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
        repository.deleteAll();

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
    /// verifying it is correctly added to the database
    @Test
    void registerUserTest() {
        assertEquals(0, repository.count());

        service.registerUser(u1);

        assertEquals(1, repository.count());

        assertNotNull(repository.findByUsername(u1.getUsername()));
        assertNull(repository.findByUsername(u2.getUsername()));
    }

    /// verifying it is correctly saved by the database
    @Test
    void registerUserDuplicateTest() {
        service.registerUser(u1);
        service.registerUser(u3);
        assertThrows(DuplicateUsernameException.class, () -> service.registerUser(u3));
        assertNotNull(repository.findByUsername(u1.getUsername()));
        assertNotNull(repository.findByUsername(u3.getUsername()));
    }

    /// Testing registerUser for birthdate checks
    @Test
    void registerUserBirthdateTest() {
        assertThrows(InvalidBirthdateException.class, () -> service.registerUser(uTooYoung));
        assertThrows(InvalidBirthdateException.class, () -> service.registerUser(uFuture));
        assertThrows(InvalidBirthdateException.class, () -> service.registerUser(uBoth));

        assertEquals(0, repository.count());
    }

    /// Testing registerUser for country check
    @Test
    void registerUserCountryTest() {
        assertThrows(InvalidCountryException.class, () -> service.registerUser(uNotFrench));

        // Birthdate checks before country check so this check doesn't execute
        // assertThrows(InvalidCountryException.class, () -> service.registerUser(uBoth));

        assertEquals(0, repository.count());
    }

    /// Testing registerUser for phone check
    @Test
    void registerUserPhoneTest() {
        assertThrows(InvalidPhoneNumberException.class, () -> service.registerUser(uWrongPhone));

        assertEquals(0, repository.count());
    }

    /// Here we quickly test getAll by adding a few users
    /// and verifying they are all here
    @Test
    void getAllTest() {
        assertEquals(0, service.getAll().size());

        service.registerUser(u1);
        service.registerUser(u2);

        List<User> users = service.getAll();

        assertEquals(2, users.size());
        System.out.println(users);

        assertTrue(users.contains(u1));
        assertTrue(users.contains(u2));
        assertFalse(users.contains(u3));

    }

    /// Here we quickly test getAll by adding a few users
    /// and verifying they are all here
    @Test
    void getUserByUsernameTest() {
        assertEquals(0, service.getAll().size());

        service.registerUser(u1);
        service.registerUser(u2);

        User firstUser = service.getUserByUsername(u1.getUsername());
        assertEquals(u1, firstUser);

        User secondUser = service.getUserByUsername(u2.getUsername());
        assertEquals(u2, secondUser);

        assertThrows(UserNotFoundException.class, () -> service.getUserByUsername("No one"));
    }
}
