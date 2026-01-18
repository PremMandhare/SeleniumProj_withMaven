package TryAndCatch;

public class ExceptionHandling {
	
	public static void Setup()
	{
		try
		{
			int a=56/0;
			System.out.println(a);
		}
		catch(Exception e)
		{
			System.out.println("Arithmetic Operation Failed");
		}
	}
	
	
	public static void main(String[] args) throws Exception {
		
		Setup();
	}

}
