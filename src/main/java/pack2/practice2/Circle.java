package pack2.practice2;

public class Circle implements Shape{

    @Override
    public double area(double radius) {

        return Shape.super.area(radius);
    }

    @Override
    public double area(int l, int b) {
        return Shape.super.area(l, b);
    }

    public static void main(String[] args) {
        Circle c = new Circle();
        c.area(12,20);
        c.area(2.5);
        System.out.println("The Area of circle is  :"+c.area(2.5));
        System.out.println("The Area of Rectangle is :"+c.area(12,20));

    }
}
