package basicSyntax.service;

import basicSyntax.dto.User;
import basicSyntax.entity.DailyLog;
import basicSyntax.repository.DailyLogRepository;
import basicSyntax.repository.UserRepository;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final MongoTemplate mongoTemplate;

    private final DailyLogRepository dailyLogRepository;



    public UserService(UserRepository userRepository,
                       DailyLogRepository dailyLogRepository,
                       MongoTemplate mongoTemplate){
        this.dailyLogRepository = dailyLogRepository;
        this.mongoTemplate = mongoTemplate;
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User getUserById(Long id){
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User Not Found"));
    }

    public Optional<User> find(Long id){
        return userRepository.findById(id);
    }

    public User createUser(User user){
        return userRepository.save(user);
    }

    public User updateUser(Long id,User user){
        User existingUser = getUserById(id);

        existingUser.setEmail(user.getEmail());
        existingUser.setName(user.getName());

        return userRepository.save(existingUser);
    }

    public void deleteUser(Long id){
        User existingUser = getUserById(id);
        userRepository.delete(existingUser);
    }

    public void findOrCreateUser(String userId,String email,String name){

    }

    public void saveBatch(List<User> users){
        userRepository.saveAll(users);
    }


    public List<DailyLog> getDailyLogs() {

        Query query = new Query();

        query.addCriteria(
                Criteria.where("salary").gt(80000)
        );

        return mongoTemplate.find(query, DailyLog.class);
    }
}
