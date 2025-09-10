package practice.practice1;

public class Overloaadingconstructors

{
    String name;
    int roll;
    Overloaadingconstructors()
    {
        name = "ABC";
        roll = 0;

    }

Overloaadingconstructors(String n,int r)
{
    name = n;
    roll =  r;


}
void show()
{
    System.out.println("Name is   :" + name);
    System.out.println("RollNo is   :" + roll);

}

    public static void main(String[] args)
    {
        Overloaadingconstructors o = new Overloaadingconstructors();
        o.show();
        Overloaadingconstructors o1 = new Overloaadingconstructors("Lakshmi",25);
        o1.show();

    }




}
