package practice.practice1;

public class Encap
{
    private String accno;
    private double balance;



    public String getAccno() {
        return accno;
    }

    public void setAccno(String accno) {
        this.accno = accno;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    void withdraw(int amount)
    {
        if (balance>=amount) {
            balance = balance - amount;
            System.out.println(balance);
        }
        else {
            System.out.println("Insufficient Funds");
        }

    }

    public static void main(String[] args) {
        Encap e = new Encap();
        e.setAccno("12345");
        e.setBalance(2000);
        e.withdraw(3000);


    }
}
