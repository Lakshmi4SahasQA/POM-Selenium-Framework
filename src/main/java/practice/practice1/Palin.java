package practice.practice1;

public class Palin {
    String input;

    void Input(String input) {
        this.input = input;

    }

    void IsPalin() {
        boolean pal = true;
        input = input.toLowerCase();
        for (int i = 0; i < input.length(); i++)
            if (input.charAt(i) != input.charAt(input.length() - 1 - i)) {
                pal = false;
                break;
            }
        if (pal == false) {
            System.out.println("No its not a palindrome");
        } else {
            System.out.println("Yes its  a palindrome");
        }


    }

    public static void main(String[] args) {
        Palin p = new Palin();
        p.Input("Madam");
        p.IsPalin();

    }

}




