import javax.json.*;
import java.io.FileWriter;

public class ProduceP {

    public static void main(String[] args) throws Exception {

        JsonArray courses = Json.createArrayBuilder().add("Java").add("Spring").add("Docker").build();
         JsonObject address= Json.createObjectBuilder().add("city", "Cairo").add("country", "Egypt").build();
        JsonObject student = Json.createObjectBuilder().add("id", 1).add("name", "Ahmed").add("age", 22).add("courses", courses)
                .add("address",address)
                .build();
                System.out.println(student);
    }
}
