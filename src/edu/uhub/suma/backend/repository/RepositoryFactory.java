package edu.uhub.suma.backend.repository;

import edu.uhub.suma.backend.jdbc.JDBCRepositoryFactory;
import edu.uhub.suma.backend.repository.memory.MemoryRepositoryFactory;

public abstract class RepositoryFactory {
    private static RepositoryFactory instance;

    public abstract UserRepository getUserRepository();

    public  RepositoryFactory getInstance(){
        return new JDBCRepositoryFactory();
    }

}
