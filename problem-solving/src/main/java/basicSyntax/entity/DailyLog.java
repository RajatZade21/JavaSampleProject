package basicSyntax.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "dailyLogs")
public class DailyLog {

    @Id
    private String id;

    private String name;

    private String logLength;


    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLogLength() {
        return logLength;
    }
}
