class Login
{
	String Username;
	String Address;
	int Phonenumber;
	String Password;
	String Re_password;
	
	Login()
	{
		Username = "";
		Address = "";
		Phonenumber = 0;
		Password = "";
		Re_password = "";
	}
	public Login (String un , String ad, int pn ,String pw ,String repw )
	{
		Username = un;
		Address = ad;
		Phonenumber = pn;
		Password = pw;
		Re_password = repw;
	}
	void message()
	{
		System.out.println("What are your waiting for " + Username + " lets go finish your bank balance!");
	}
}