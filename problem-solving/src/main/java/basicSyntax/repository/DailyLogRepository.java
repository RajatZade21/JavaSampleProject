package basicSyntax.repository;

import basicSyntax.entity.DailyLog;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface DailyLogRepository extends MongoRepository<DailyLog,String> {

    List<DailyLog> findByDailyLog(String department);

    List<DailyLog> findBySalaryGreaterThan(double salary);

}
