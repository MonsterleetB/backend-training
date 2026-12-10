package personal.backend_training.controllers;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import personal.backend_training.entities.User;
import personal.backend_training.exceptions.*;
import personal.backend_training.logging.LoggingAspect;
import personal.backend_training.services.UserService;

import java.util.List;

@RestController
public class UserController {
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@Valid @RequestBody User user) {
        logger.info("Attempt to log user : {}", user.toString());
        try {
            service.registerUser(user);
            logger.info("User succesfully logged : {}", user.toString());
        } catch (DuplicateUsernameException e) {
            logger.error("User with identical username already exists : {}", user.toString());
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        } catch (InvalidBirthdateException | InvalidCountryException | InvalidPhoneNumberException e) {
            logger.error("Invalid user info : {}", user.toString());
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<User> getAll() {
        logger.info("Getting all users");
        return service.getAll();
    }

    @GetMapping(params = "username")
    @ResponseStatus(HttpStatus.OK)
    public User getUserByUsername(@RequestParam String username) {
        logger.info("Attempt to get user with username : {}", username);
        try {
            User result = service.getUserByUsername(username);
            logger.info("Successfully obtained user : {}", result);
            return result;
        } catch (UserNotFoundException e) {
            logger.warn("Couldn't find any users with username : {}", username);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }




}
