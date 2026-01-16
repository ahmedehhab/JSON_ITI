import javax.json.bind.Jsonb;
import javax.json.bind.JsonbBuilder;
import java.io.FileReader;
import java.util.*;

public class Binding {

    public static void main(String[] args) throws Exception {

        Jsonb jsonb = JsonbBuilder.create();
        Student student = new Student();
        student.setName("Ahmed");
        student.setAge(20);
        student.setSkills(List.of("Java", "Python", "SQL"));
        student.setAddress(new Address("Cairo","Egypt"));

       String result =jsonb.toJson(student);
        System.out.println(result);
         System.out.println();
        Student ahmed =jsonb.fromJson(result,Student.class);
        System.out.println(ahmed);
        System.out.println("----------------------------------------------------------------");
        

        Student[] students = new Student[] {
            new Student("Ahmed", 20, List.of("Java","Python"),new Address("Cairo","Egypt")),
            new Student("Sara", 22, List.of("SQL","JS"),new Address("Alex","Egypt"))
        };

            String result2 =jsonb.toJson(students);
            System.out.println(result2);
            System.out.println();

            Student []arr =jsonb.fromJson(result2,Student[].class);
          
            for(Student s:arr){
                System.out.println(s);
            }

        System.out.println("----------------------------------------------------------------");

           List<Student> studentss = new ArrayList<>();

        studentss.add(new Student("Ahmed", 20,List.of("Java", "Python"),new Address("Cairo", "Egypt")));

        studentss.add(new Student("Sara", 22,List.of("SQL", "JavaScript"),new Address("Alex", "Egypt")));

        studentss.add(new Student("Omar", 21,List.of("HTML", "CSS"),new Address("Giza", "Egypt")));
    
    String result3=jsonb.toJson(studentss);

         System.out.println(result3);
         System.out.println();
         List<Student> lists = jsonb.fromJson(result3, new ArrayList().getClass());
        for(Student s:studentss){
                System.out.println(s);
            }

         jsonb.close();
    }
}
