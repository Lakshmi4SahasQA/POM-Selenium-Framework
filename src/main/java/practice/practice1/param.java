package practice.practice1;

public class param {
    String title;
    String author;
    float price;
    public param(String t,String a,float p)
    {
        this.title = t;
        this.author = a;
        this.price = p;

    }
    void showdet()
    {
        System.out.println("Title is  :"+ title);
        System.out.println("Title is  :"+ author);
        System.out.println("Title is  :"+ price);

    }

    public static void main(String[] args) {
        param p = new param("Idiot Brain","Dave",50);
        p.showdet();
    }

}
