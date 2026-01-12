class Student {

    String name;
    int marks;

    void setDetails(String n, int m) {
        name = n;
        marks = m;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class MethodsInstanceDemo {
    public static void main(String[] args) {

        Student s1 = new Student();

        s1.setDetails("Amit", 85);
        s1.display();
    }
}
