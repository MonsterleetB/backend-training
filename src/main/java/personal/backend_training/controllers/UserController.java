package personal.backend_training.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import personal.backend_training.entities.User;
import personal.backend_training.exceptions.DuplicateUsernameException;
import personal.backend_training.exceptions.InvalidBirthdateException;
import personal.backend_training.exceptions.InvalidCountryException;
import personal.backend_training.exceptions.InvalidPhoneNumberException;
import personal.backend_training.services.UserService;

import java.util.List;

@RestController
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@Valid @RequestBody User user) {
        try {
            service.registerUser(user);
        } catch (DuplicateUsernameException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        } catch (InvalidBirthdateException | InvalidCountryException | InvalidPhoneNumberException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<User> getAll() {
        return service.getAll();
    }




}
