package edu.uhub.suma.backend.repository.jdbc;

import edu.uhub.suma.backend.repository.RepositoryFactory;
import edu.uhub.suma.backend.repository.UserRepository;

public class JDBCRepositoryFactory extends RepositoryFactory {
    @Override
    public UserRepository getUserRepository() {
        return new JDBCRepository();
    }
}
