package practice.practice1;

import java.util.concurrent.Callable;

public class Circle {
    double radius;
    public Circle()
    {
        radius = 1.0;

    }
    Circle(double r)
    {
        this.radius = r;

    }
    double Calculate()
    {
        return         ((Math.PI)*radius*radius)/2;

    }

    public static void main(String[] args) {
        Circle c = new Circle();
        Circle c1 = new Circle(6.5);
        c.Calculate();
        c1.Calculate();
        System.out.println("The Area of Circle is  :"+ c.Calculate());
        System.out.println("The Area of Circle is  :"+ c1.Calculate());






    };

}
