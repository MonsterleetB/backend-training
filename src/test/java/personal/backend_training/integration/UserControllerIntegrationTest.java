package personal.backend_training.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.client.RestTestClient;
import personal.backend_training.entities.User;
import personal.backend_training.services.UserService;
import personal.backend_training.utils.TestUsers;

import java.time.LocalDate;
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
    User uFuture = TestUsers.testUserFuture();
    User uNotFrench = TestUsers.testUserNotFrench();
    User uWrongPhone = TestUsers.testUserWrongPhone();


    /// Start to finish test, just to check basic features are working correctly
    @Test
    void endToEndTest() {
        // Register User1
        restTestClient.post()
                .uri("/")
                .body(u1)
                .exchange()
                .expectStatus().isCreated();

        // Register User2
        restTestClient.post()
                .uri("/")
                .body(u2)
                .exchange()
                .expectStatus().isCreated();

        // Get all users
        restTestClient.get()
                .uri("/")
                .exchange()
                .expectStatus().isOk()
                .expectBody(new ParameterizedTypeReference<List<User>>() {});

        // Get specific user
        restTestClient.get()
                .uri("/?username="+u1.getUsername())
                .exchange()
                .expectStatus().isOk()
                .expectBody(User.class);
    }

    /// Check all the created error handling
    @Test
    void errorsTest() {
        // duplicated username check
        restTestClient.post()
                .uri("/")
                .body(u3)
                .exchange()
                .expectStatus().isCreated();

        restTestClient.post()
                .uri("/")
                .body(u3)
                .exchange()
                .expectStatus().isEqualTo(HttpStatus.CONFLICT);

        // user too young
        restTestClient.post()
                .uri("/")
                .body(uTooYoung)
                .exchange()
                .expectStatus().isBadRequest();

        // user from the future
        restTestClient.post()
                .uri("/")
                .body(uFuture)
                .exchange()
                .expectStatus().isBadRequest();

        // wrong country
        restTestClient.post()
                .uri("/")
                .body(uNotFrench)
                .exchange()
                .expectStatus().isBadRequest();

        // invalid phone
        restTestClient.post()
                .uri("/")
                .body(uWrongPhone)
                .exchange()
                .expectStatus().isBadRequest();
    }

    /// Check all the automatic error handling
    @Test
    void automatedErrorsTest() {
        // Blank username check
        User blank = new User("   ", LocalDate.of(1999, 1, 1), "France");
        restTestClient.post()
                .uri("/")
                .body(blank)
                .exchange()
                .expectStatus().isBadRequest();

        // username too long check
        User tooLong = new User("A".repeat(100), LocalDate.of(1999, 1, 1), "France");
        restTestClient.post()
                .uri("/")
                .body(tooLong)
                .exchange()
                .expectStatus().isBadRequest();

        // empty date
        User noDate = new User("testNoDate", null, "France");
        restTestClient.post()
                .uri("/")
                .body(noDate)
                .exchange()
                .expectStatus().isBadRequest();

        // empty country
        User noCountry = new User("testNoCountry", LocalDate.of(1999, 1, 1), null);
        restTestClient.post()
                .uri("/")
                .body(noCountry)
                .exchange()
                .expectStatus().isBadRequest();
    }

    /// test getting unknown user
    @Test
    void getUnknownUserTest() {
        restTestClient.get()
                .uri("/?username=NoOne")
                .exchange()
                .expectStatus().isNotFound();
    }
}
