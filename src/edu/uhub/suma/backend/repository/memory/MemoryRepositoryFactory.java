package edu.uhub.suma.backend.repository.memory;

import edu.uhub.suma.backend.repository.RepositoryFactory;
import edu.uhub.suma.backend.repository.UserRepository;

public class MemoryRepositoryFactory extends RepositoryFactory  {
    @Override
    public UserRepository getUserRepository(){
        return new MemoryUserRepository();
    }
}
