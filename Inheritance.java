class Shape{
    public void area(){
        System.out.println("Displays area");
    }
}

class Triangle extends Shape{
    public void area(int length , int height){
        System.out.println(1/2*length*height);
    }
}

public class Inheritance{
    public static void main(String args[]){
        Triangle t = new Triangle(12 , 4);
        t.shape();
    }
}