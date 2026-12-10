package personal.backend_training.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;
import personal.backend_training.entities.User;
import personal.backend_training.exceptions.*;
import personal.backend_training.services.UserService;
import personal.backend_training.utils.TestUsers;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

// Don't need to specify controller, but it's just in case we add more later
@WebMvcTest(UserController.class)
@AutoConfigureRestTestClient
class UserControllerTest {
    @Autowired
    private RestTestClient restTestClient;

    @MockitoBean
    UserService service;

    User dummy = TestUsers.testUserDummy();

    /// Test that correct HTTP code is returned
    @Test
    void registerTest() {
        restTestClient.post()
                .uri("/")
                .body(dummy)
                .exchange()
                .expectStatus().isCreated();

        // Test for duplicate name
        doThrow(new DuplicateUsernameException("")).when(service).registerUser(dummy);

        restTestClient.post()
                .uri("/")
                .body(dummy)
                .exchange()
                .expectStatus().isEqualTo(HttpStatus.CONFLICT);

        // Test for birthdate error
        doThrow(new InvalidBirthdateException("")).when(service).registerUser(dummy);

        restTestClient.post()
                .uri("/")
                .body(dummy)
                .exchange()
                .expectStatus().isBadRequest();

        // Test for country error
        doThrow(new InvalidCountryException("")).when(service).registerUser(dummy);

        restTestClient.post()
                .uri("/")
                .body(dummy)
                .exchange()
                .expectStatus().isBadRequest();

        // Test for phone number error
        doThrow(new InvalidPhoneNumberException("")).when(service).registerUser(dummy);

        restTestClient.post()
                .uri("/")
                .body(dummy)
                .exchange()
                .expectStatus().isBadRequest();
    }

    /// Test that correct HTTP code is returned
    @Test
    void getAllTest() {
        restTestClient.get()
                .uri("/")
                .exchange()
                .expectStatus().isOk();
    }

    /// Test that correct HTTP code is returned when user is not found
    @Test
    void getUserByUsernameTest() {
        when(service.getUserByUsername(dummy.getUsername())).thenReturn(dummy);

        restTestClient.get()
                .uri("/?username="+dummy.getUsername())
                .exchange()
                .expectStatus().isOk()
                .expectBody(User.class);

        doThrow(new UserNotFoundException("")).when(service).getUserByUsername(dummy.getUsername());

        restTestClient.get()
                .uri("/?username="+dummy.getUsername())
                .exchange()
                .expectStatus().isNotFound();

    }

}