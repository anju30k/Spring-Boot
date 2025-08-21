//Example of Constructor Base injection

public class Student {
    private String name;
    private String city;

    // constructor
    public Student(String name, String city) {
        this.name = name;
        this.city = city;
    }

    @Override
    public String toString() {
        return "Student[name=" + name + ", city=" + city + "]";
    }

}
