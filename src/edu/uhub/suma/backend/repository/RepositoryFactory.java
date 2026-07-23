package edu.uhub.suma.backend.repository;

import edu.uhub.suma.backend.repository.jdbc.JDBCRepositoryFactory;

public abstract class RepositoryFactory {
    private static RepositoryFactory instance;

    public abstract UserRepository getUserRepository();

    public  RepositoryFactory getInstance(){
        return new JDBCRepositoryFactory();
    }

}
