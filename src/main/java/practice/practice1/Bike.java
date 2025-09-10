package practice.practice1;

public class Bike extends Car
{
    void move()
    {
        System.out.println("Bike is Moving");
    }

    public static void main(String[] args) {
        Bike b = new Bike();
        b.move();



    }
}
