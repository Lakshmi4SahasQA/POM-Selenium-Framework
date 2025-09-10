package practice.practice1;

public class ArraySum {


    public static void main(String[] args) {
        float [] num = {5.5f,6.5f,7.5f,8.5f};
        float sum = 0;

        for (int i = 0; i < num.length; i++) {

           sum = sum +num[i];


        }
        System.out.println(sum);


    }
}
