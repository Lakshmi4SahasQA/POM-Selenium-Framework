package practice.practice1;

public class Override {
    String name;
    int age;

    Override(String n, int a) {
        name = n;
        age = a;
    }

    void showdetails() {
        System.out.println("Name is  :" + name);
        System.out.println("Age is  :" + age);
    }

}


    class child extends Override
{
        String sub;

    child(String n, int a,String s) {
        super(n, a);
        this.sub = s;
    }
    void showdetails()
    {
        super.showdetails();
        System.out.println("Subject is  :"+sub);
    }

    public static void main(String[] args)
    {
        child c = new child("Lakshmi",25,"English");
        c.showdetails();


    }


    }


