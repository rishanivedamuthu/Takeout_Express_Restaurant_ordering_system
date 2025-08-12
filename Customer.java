import java.util.*;
class Customer
{
	public static void main(String[]args)
	{
		String un, ad , pw , repw , loginpm , ya="YES" , un1,pw1;
		int  pn ;
		Scanner sc = new Scanner(System.in);
		Login lg = new Login();
		Menu mn = new Menu();
		
		System.out.println("                     Welcome to Poppys!                  ");
		System.out.println("Best cooks and Best delivery guys are all at your service");
		System.out.println("*********************************************************");		
		System.out.println("Please Sign-in");
		System.out.println("Enter your Name:");
		un = sc.next();
		System.out.println("Enter your Address:" );
		ad = sc.next();
		System.out.println("Enter your Phone Number:");
		pn = sc.nextInt();
		System.out.println("Set your Password:");
		pw = sc.next();
		if(pw.length()>8)
		{
			System.out.println("Re-enter your password:");
			repw = sc.next();
		
			if(pw.equals(repw))
			{
				System.out.println("If you want to login , Enter YES");
				loginpm=sc.next();
				if(ya.equalsIgnoreCase(loginpm))
				{
					System.out.println("Enter your Username:");
					un1=sc.next();
					System.out.println("Enter your Password:");
					pw1=sc.next();
					if(un.equals(un1)&&pw.equals(pw1))
					{
						System.out.println("You have Successfully Login");
						lg.message();	
					}
					else
					{
						System.out.println("Incorrect username");
					}
			lg = new Login(un,ad,pn,pw,repw);					
				}
			}
		}
		else
			{
				System.out.println("Inefficient password");
			}
			
		for(int i=0;i<=8;i++)
		{	
		System.out.println("          Choose your favourite Restaurant:          ");
		System.out.println();

		//Choose your Restaurant
		while(true){
			System.out.println("Enter G: Geetham ");
			System.out.println("Enter M : Murugan Idli ");
			System.out.println("Enter P : Pizza Hut ");
			System.out.println("Enter Z : Zaitoon ");
			System.out.println("Enter H : Hydrebad Biriyani");
			System.out.println("Enter L : Les Amis");
			System.out.println("Enter E : To Exit ");

			System.out.println();
			System.out.println("Enter your choice:");
			String choice = sc.next();

			switch(choice){
			case "G": System.out.println("	Poppys Welcome you to Geetham	");
			mn.Geetham();
			break;
			case "M": System.out.println("	Poppys Welcome you to Murugan Idli	");
			mn.MuruganIdli();
			break;
			case "P": System.out.println("	Poppys Welcome you to Pizza Hut	");
			mn.PizzaHut();
			break;
			case "Z": System.out.println("	Poppys Welcome you to Zaitoon	");
			mn.Zaitoon();
			break;
			case "H": System.out.println("	Poppys Welcome you to Hydrebad Biriyani    ");
			mn.HydrebadBiriyani();
			break;			
			case "L": System.out.println("	Poppys Welcome you to Les Amis");
			mn.LesAmis();
			break;
			case "E": System.out.println("Thanks for ordering from Poppys. Hope your food makes you happy just like our service.");
			System.exit(0);
			break;
			default: System.out.println("Incorrect input!!! Please re-enter choice from ");
			}
		}	
		}		
	}
}