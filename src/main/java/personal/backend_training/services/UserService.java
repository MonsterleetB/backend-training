package personal.backend_training.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import personal.backend_training.entities.User;
import personal.backend_training.exceptions.InvalidBirthdateException;
import personal.backend_training.exceptions.InvalidCountryException;
import personal.backend_training.exceptions.DuplicateUsernameException;
import personal.backend_training.repositories.UserRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class UserService {
    private static final int MAJORITY_AGE = 18;

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    /// Adds a new user to the database
    /// @param user newly created user (received from controller)
    @Transactional
    public void registerUser(User user) throws DuplicateUsernameException, InvalidBirthdateException, InvalidCountryException {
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

        repository.save(user);
    }

    /// Gets all users from the database
    /// @return a list of users
    public List<User> getAll() {
        return repository.findAll();
    }
}
