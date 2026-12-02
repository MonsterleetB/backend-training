package personal.backend_training.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;
import personal.backend_training.entities.User;
import personal.backend_training.services.UserService;
import personal.backend_training.utils.TestUsers;

import static org.junit.jupiter.api.Assertions.*;

// Don't need to specify controller, but it's just in case we add more later
@WebMvcTest(UserController.class)
@AutoConfigureRestTestClient
class UserControllerTest {
    @Autowired
    private RestTestClient restTestClient;

    @MockitoBean
    UserService service;

    User u1 = TestUsers.testUser1();
    User u2 = TestUsers.testUser2();
    User u3 = TestUsers.testUser3();
    User uTooYoung = TestUsers.testUserTooYoung();
    User uNotFrench = TestUsers.testUserNotFrench();
    User uBoth = TestUsers.testUserForeignYoung();

    /// Test that correct HTTP code is returned
    @Test
    void registerTest() {
        restTestClient.post()
                .uri("/")
                .body(u1)
                .exchange()
                .expectStatus().isCreated();
    }

    /// Test that correct HTTP code is returned
    @Test
    void getAllTest() {
        restTestClient.get()
                .uri("/")
                .exchange()
                .expectStatus().isOk();
    }

}