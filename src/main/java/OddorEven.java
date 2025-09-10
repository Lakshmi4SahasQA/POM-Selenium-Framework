
public class OddorEven {
	int num1;
	public OddorEven(int a)
	{
		this.num1=a;
		if(a%2 == 0)
		{
	        System.out.println("It is Even: ");
		}
	        else
	        {
	        System.out.println("It is Odd: ");
	        }

	}
		
	
    public static void main(String[] args) {
    	OddorEven o = new OddorEven(24);
    	
    	
    }


}
