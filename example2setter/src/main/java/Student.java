//Example of Setter Base injection

public class Student {
    private String city;

    // setter method
    public void setcity(String city) {
        this.city = city;
    }

    public void getmsg(String name) {
        System.out.println("Hello to " + name + ", " + city);
    }
}
