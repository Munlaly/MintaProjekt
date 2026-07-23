import edu.uhub.suma.backend.repository.jdbc.JDBCRepositoryFactory;
import edu.uhub.suma.backend.model.User;
import edu.uhub.suma.backend.repository.RepositoryFactory;
import edu.uhub.suma.backend.repository.UserRepository;
import edu.uhub.suma.backend.repository.memory.MemoryRepositoryFactory;

import java.util.List;

public class Main {
    public static void main(String[] args){
        RepositoryFactory repositoryFactory = new MemoryRepositoryFactory();
        RepositoryFactory jdbcFactory = new JDBCRepositoryFactory();
        UserRepository repository = jdbcFactory.getUserRepository();

        // delete existing users
        List<User> users = repository.findAll();

        users.forEach((user) -> {
                repository.delete(user);
        });

        User user1 = new User("szaszisti","isti123");
        User user2 = new User("Danielboss", "daniel1234");
        User user3 = new User("Karesz", "goatkarcsi");

        repository.save(user1);
        repository.save(user2);
        repository.save(user3);

       User searchedByNameUser = repository.findByUsername("szaszisti");
       if(searchedByNameUser != null){
           if (searchedByNameUser.equals(user1)){
               System.out.println("findByUsername Works");
           }
           User searchedByIdUser = repository.findById(searchedByNameUser.getId());
           if (searchedByIdUser != null ){
               if (searchedByNameUser.equals(searchedByIdUser)){
                   System.out.println("findById works");
               }
               else {
                   System.out.println("searchedByIdUser is null");
               }
           }

       }
       else{
           System.out.println("searchedByNameUser is null");
       }

        users = repository.findAll();

        users.forEach(user -> {
            System.out.println(user.toString());
        });

        users.getLast().setPassword("daniel123");
        User updatedUser = repository.update(users.getLast());
        System.out.println(repository.findByUsername("Karesz"));
    }
}
