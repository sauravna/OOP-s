class pen{
    String color;
    String type;

    public void write(){
        System.out.println("writting something");
    }

    public void printColor(){
        System.out.println(this.color);
    }
    public void printType(){
        System.out.println(this.type);
    }

    //constructure
    //non-parameterized constructure
    // Student(){
    //     System.out.println("Constructure called");
    // }

    

}
class Student{
    String name;
    int age;
    int marks;

    public void StudentInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }

    Student(String name, int age){
        this.name = name;
        this.age = age;
    }
}
public class oops{
    public static void main(String args[]){
    Student s = new Student("saurav" , 22);
    s.StudentInfo();
    }
}