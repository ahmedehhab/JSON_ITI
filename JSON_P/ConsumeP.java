import javax.json.*;
import java.io.FileReader;

public class ConsumeP {

    public static void main(String[] args) throws Exception {


        JsonReader jsonReader =Json.createReader(new FileReader("../data.json"));

        JsonObject jsonObject = jsonReader.readObject();
        jsonReader.close();

        String name = jsonObject.getString("name");
        int age = jsonObject.getInt("age");

        JsonArray skills = jsonObject.getJsonArray("skills");
        JsonObject address = jsonObject.getJsonObject("address");

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);

        System.out.println("Skills:");
        for (JsonValue skill : skills) {
            System.out.println("- " + ((JsonString) skill).getString());
        }

        System.out.println("City: " + address.getString("city"));
        System.out.println("Country: " + address.getString("country"));
    }
}
