package personal.backend_training.integration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import personal.backend_training.entities.User;
import personal.backend_training.repositories.UserRepository;
import personal.backend_training.services.UserService;
import personal.backend_training.utils.TestUsers;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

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
    User uNotFrench;
    User uBoth;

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
        uNotFrench = TestUsers.testUserNotFrench();
        uBoth = TestUsers.testUserForeignYoung();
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
}
