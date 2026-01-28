
class Student {
    private int id;
    private String name;
    private double cgpa;

    // Constructor
    public Student(int id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        setCgpa(cgpa); // Use setter to validate CGPA
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getCgpa() {
        return cgpa;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCgpa(double cgpa) {
        if (cgpa >= 0.0 && cgpa <= 4.0) {
            this.cgpa = cgpa;
        } else {
            System.out.println("Invalid CGPA. Must be between 0.0 and 4.0. Setting to 0.0 by default.");
            this.cgpa = 0.0;
        }
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", CGPA: " + cgpa);
    }
}

public class MainStudent {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Alice", 3.8);
        Student s2 = new Student(102, "Bob", 4.5); // Invalid CGPA, will be set to 0.0

        s1.display();
        s2.display();
    }
}
