package pack2.practice2;

public interface Shape {

    default double area(double radius){

        return Math.PI*radius*radius;

    }

    default double area(int l, int b) {
        return l*b;
    }

}
