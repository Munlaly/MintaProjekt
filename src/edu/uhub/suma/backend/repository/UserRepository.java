package edu.uhub.suma.backend.repository;

import edu.uhub.suma.backend.model.User;

public interface UserRepository extends BaseRepository <User, Long>{
    User findByUsername(String username);


}
