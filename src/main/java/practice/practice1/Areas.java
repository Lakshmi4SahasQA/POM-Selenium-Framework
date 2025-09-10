package practice.practice1;

public class Areas {
    int length;
    int breadth;
    public Areas(int l,int b)
    {
        this.length = l;
        this.breadth = b;
    }
    void Calculate()
    {
        int area;
        area = (length*breadth);
        System.out.println("The area of Rectangle is  :"+ area);
    }

    public static void main(String[] args) {
        Areas a = new Areas(20,15);
        Areas a1 = new Areas(22,33);
        a.Calculate();
        a1.Calculate();


    }
}
