class person{
    int age = 20;
    String name = "Priya";
void displayPerson(){
    System.out.println("Age "+age);
    System.out.println("Name "+name);
}
}
class Student extends person{
    int roll_no = 101;

    void displayStudent(){
        System.out.println("Roll No "+ roll_no);
    }
}
public class Experiment3 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.displayPerson();
        s1.displayStudent();

    }
}
