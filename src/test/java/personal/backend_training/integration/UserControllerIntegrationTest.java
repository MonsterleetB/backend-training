package personal.backend_training.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.test.web.servlet.client.RestTestClient;
import personal.backend_training.entities.User;
import personal.backend_training.services.UserService;
import personal.backend_training.utils.TestUsers;

import java.util.List;

@SpringBootTest
@AutoConfigureRestTestClient
public class UserControllerIntegrationTest {
    @Autowired
    UserService service;

    @Autowired
    private RestTestClient restTestClient;

    User u1 = TestUsers.testUser1();
    User u2 = TestUsers.testUser2();
    User u3 = TestUsers.testUser3();
    User uTooYoung = TestUsers.testUserTooYoung();
    User uNotFrench = TestUsers.testUserNotFrench();
    User uBoth = TestUsers.testUserForeignYoung();

    /// Start to end test, just to check basic features are working correctly
    @Test
    void startToEndTest() {
        restTestClient.post()
                .uri("/")
                .body(u1)
                .exchange()
                .expectStatus().isCreated();

        restTestClient.post()
                .uri("/")
                .body(u2)
                .exchange()
                .expectStatus().isCreated();

        restTestClient.get()
                .uri("/")
                .exchange()
                .expectStatus().isOk()
                .expectBody(new ParameterizedTypeReference<List<User>>() {});
    }
}
