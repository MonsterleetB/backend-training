package personal.backend_training.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import personal.backend_training.entities.User;
import personal.backend_training.repositories.UserRepository;

import java.util.List;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    /// Adds a new user to the database
    /// @param user newly created user (received from controller)
    @Transactional
    public void registerUser(User user) {
        repository.save(user);
    }

    /// Gets all users from the database
    /// @return a list of users
    public List<User> getAll() {
        return repository.findAll();
    }
}
