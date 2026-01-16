
import java.util.*;
public class Student {
    private String name;
    private int age;
    private List<String> skills;
    private Address address;     
   
   public Student(){}
  public Student(String name,int age,List<String> skills,Address address){
    this.name=name;
    this.age=age;
    this.skills=skills;
    this.address=address;
  }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

     @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Student { ");
        sb.append("name='").append(name).append('\'');
        sb.append(", age=").append(age);
        sb.append(", skills=").append(skills);
        if (address != null) {
            sb.append(", address=").append(address.toString());
        }
        sb.append(" }");
        return sb.toString();
    }
}