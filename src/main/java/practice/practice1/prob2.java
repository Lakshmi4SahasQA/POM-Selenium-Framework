package practice.practice1;

public class prob2 {

    String name;
    float sal;
    public prob2()
    {
        name = "NA";
        sal = 0f;

    }
    void Display(){
        System.out.println("Employee name is  :"+name);
        System.out.println("Salary is  :"+sal);
    }

    public static void main(String[] args) {
        prob2 p2 = new prob2();
        p2.Display();

    }
}
