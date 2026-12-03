class student
{
    int roll_no;
    String name;
    //default constructor
    student(){
        roll_no = 0;
        name = "unknown";
    }
    //paramaterized  constructor
    student(int r,String n){
        roll_no = r;
        name = n;
    }
    void display(){
        System.out.println("Roll No " + roll_no);
        System.out.println("Name " + name);
    }
};
class Practise_EXP1 {
    public static void main(String[] args) {
        
        student s1 = new student();
        student s2 = new student( 101,  "priya");
        s1.display();
        s2.display();
    }
}
