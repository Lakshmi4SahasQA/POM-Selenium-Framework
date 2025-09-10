package practice.practice1;

public class Reverse {
    String input;

    public String getInput() {
        return input;
    }

    public void setInput(String input) {
        this.input = input;
    }
    void ReverseString()
    {
        for (int i = input.length()-1; i>=0;i--)

        {
            String ch = String.valueOf(input.charAt(i));
            System.out.print(ch);
        }
    }

    public static void main(String[] args) {
        Reverse r = new Reverse();
        //r.getInput();
        r.setInput("Automation");
        r.ReverseString();

    }
}
