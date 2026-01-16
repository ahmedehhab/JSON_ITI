import com.google.gson.Gson;
import java.util.*;

public class GSONN {
    public static void main (String args[]){
        Gson gson=new Gson();
        Student student = new Student();
        student.setName("Ahmed");
        student.setAge(20);
        student.setSkills(List.of("Java", "Python", "SQL"));
        student.setAddress(new Address("Cairo","Egypt"));

        String result = gson.toJson(student);
        System.out.println(result);
        System.out.println();

        Student ahmed = gson.fromJson(result, Student.class);
        System.out.println(ahmed);
    }
}