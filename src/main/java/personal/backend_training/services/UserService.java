package personal.backend_training.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import personal.backend_training.entities.User;
import personal.backend_training.exceptions.*;
import personal.backend_training.repositories.UserRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.regex.Pattern;

@Service
public class UserService {
    private static final int MAJORITY_AGE = 18;

    private final UserRepository repository;

    private static final Pattern PHONE_NUMBER_PATTERN = Pattern.compile("^(\\+33|0)( |\\-|)[1-9](([0-9]{2})|(( |\\-)[0-9]{2})){4}$");

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    /// Adds a new user to the database
    /// @param user newly created user (received from controller)
    @Transactional
    public void registerUser(User user) throws DuplicateUsernameException, InvalidBirthdateException, InvalidCountryException, InvalidPhoneNumberException {
        // Most Username checks are covered by the annotations in entity
        // Duplicate username check
        if (repository.findByUsername(user.getUsername()) != null) {
            throw new DuplicateUsernameException("Username is already used by another user");
        }

        // Birthdate Future check
        if (user.getBirthdate().isAfter(LocalDate.now())) {
            throw new InvalidBirthdateException("Birthdate set after current day.");
        }

        // Birthdate Too young check
        if (user.getBirthdate().isAfter(LocalDate.now().minusYears(MAJORITY_AGE))) {
            throw new InvalidBirthdateException("User must be an adult.");
        }

        // Set country to upper case for consistency
        user.setCountry(user.getCountry().toUpperCase());

        // Country check
        if (!List.of("FR","FRANCE").contains(user.getCountry())) {
            throw new InvalidCountryException("User must reside in France.");
        }

        // Gender check is done automatically since it's an ENUM

        // Phone number check
        if (user.getPhoneNumber() == null || user.getPhoneNumber().isBlank()) {
            user.setPhoneNumber(null);
        } else if (!PHONE_NUMBER_PATTERN.matcher(user.getPhoneNumber()).matches()) {
            // Homemade regex to check phone numbers in various formats (starting with 0/+33, spaces or not, ...)
            throw new InvalidPhoneNumberException("Phone number format is invalid");
        }

        repository.save(user);
    }

    /// Gets all users from the database
    /// @return a list of users
    public List<User> getAll() {
        return repository.findAll();
    }

    /// Gets a user from its username
    /// @param username the username of the wanted user
    /// @return the user if found, otherwise null
    public User getUserByUsername(String username) throws UserNotFoundException {
        User foundUser = repository.findByUsername(username);
        if (foundUser == null) {
            throw new UserNotFoundException("No user with that user name was found");
        }
        return foundUser;
    }
}
