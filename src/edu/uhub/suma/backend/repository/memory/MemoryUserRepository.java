package edu.uhub.suma.backend.repository.memory;

import edu.uhub.suma.backend.model.User;
import edu.uhub.suma.backend.repository.UserRepository;

public class MemoryUserRepository extends MemoryRepository<User> implements UserRepository {
    @Override
    public User findByUsername(String username) {
        return map.values()
                .stream()
                .filter(user -> user.getUsername().equals(username))
                .findAny()
                .orElse(null);
    }
}
