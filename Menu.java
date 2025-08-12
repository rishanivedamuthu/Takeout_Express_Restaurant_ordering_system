import java.util.Scanner;
class Menu 
{
	//price for Geetham
	int Poori = 30;
	int Dosai = 30;
	int Uthapam = 30;
	int RasamRice = 80;
	int SambarRice = 80;
	int CurdRice = 80;
	int Pulav = 250;
	int Naan = 60;
	int StuffedParatha = 100;
	int StuffedKulcha = 100;
	int StuffedNaan = 100;
	int CheeseKulcha = 120;
	int TawaPaneer = 195;
	int KadalPaneer = 285;
	int VegCurry = 160;
	
	//price for muguran idli
	int Idli = 19;
	int Pongal = 40;
	int PodiIdli = 32;
	int RavaDosai = 100;
	int MysoreDosai = 100;
	int ChettinadMasalaDosai = 150;
	int SweetPongal = 55;
	int VadaKari = 29;
	int MedhuVadai = 32;
	int SamabarVadai = 65;
	
	//Pizza Hut
	int VegDelight = 279;
	int Margherita = 150;
	int TandooriPaneer = 256;
	int CornCheese = 256;
	int ChickenSausage = 350;
	int ChickenPepperoni = 390;
	int GarlicBread = 120;
	int ChocoLava = 100;
	
	//Zaitoon
	int KoziDajaj = 220;
	int RaanBiriyani = 280;
	int ChickenNoodles = 180;
	int TomatoSoup = 100;
	int MashroomSoup = 140;
	int CornSoup = 100;
	int KothuParatha = 280;
	int Paratha = 100;
	int Roti = 65;
	int FishCurry = 320;
	int Prawnmasala = 290;
	int EggMasala = 190;
	int BBQKebab = 360;
	int LahamRiyesh = 50;
	int FishFinger = 390;
	
	//HydrebadBiriyani
	int MuttonBiriyani =260;
	int ChickenBiriyani = 190;
	int Kushka = 150;
	int Tandoori = 260;
	int GrillChicken = 360;
	
	//LesAmis
	int CottonCandy = 90;
	int Oreofudge = 90;
	int SaltedCaramel = 90;
	int VanillaCrumbie = 90; 
	int RoastedAlmond = 90;
	int CookieCrumble = 90;
	int CaramelSauce = 19;
	int ChocoChips = 19;
	
	static int ch;
    static int quantity;
    static int total;
    String again;

    Scanner sc = new Scanner(System.in);

	
	public  void Geetham()
	{
		System.out.println("**********************MENU*********************");
		System.out.println("***********************************************");
		System.out.println("                   BREAKFAST                   ");
		System.out.println("1.  POORI                                  30/-");
		System.out.println("2.  DOSAI                                  30/-");
		System.out.println("3.  UTHAPAM                                30/-");
		System.out.println("                 INDIAN BREADS                 ");
		System.out.println("4.  NAAN                                   60/-");
		System.out.println("5.  CHEESE KULCHA                         120/-");
		System.out.println("6.  STUFFED PARATHA                       100/-");
		System.out.println("7.  STUFFED KULCHA                        100/-");
		System.out.println("8. STUFFED NAAN                          100/-");
		System.out.println("                      GRAVY                    ");
		System.out.println("9.  TAWA PANEER                          195/-");
		System.out.println("10.  KADAL PANEER                         285/-");
		System.out.println("11.  VEG CURRY                            160/-");
		System.out.println("                      RICE                     ");
		System.out.println("12.  SAMBAR RICE                           80/-");
		System.out.println("13.  RASAM RICE                            80/-");
		System.out.println("14.  CURD RICE                             90/-");
		System.out.println("15.  PULAU                                250/-");
		System.out.println("16.  Exit                                      ");
        System.out.println("===============================================");
        System.out.println("      What Do you Want to Order Today??        ");		
        System.out.println("===============================================");
		while (true)
			{
            System.out.print("Enter Your Choice ");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("You have Selected Poori");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * Poori;

                    break;

                case 2:
                    System.out.println("You have Selected Dosai");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * Dosai;

                    break;

                case 3:
                    System.out.println("You have Selected Uthapam");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * Uthapam;

                    break;
                case 4:
                    System.out.println("You have Selected Naan ");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * Naan ;

                    break;
                case 5:
                    System.out.println("You have Selected CheeseKulcha");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * CheeseKulcha;

                    break;

                case 6:
                    System.out.println("You have Selected StuffedParatha");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * StuffedParatha;

                    break;

                case 7:
                    System.out.println("You have Selected StuffedKulcha");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * StuffedKulcha;

                    break;
					
				case 8:
                    System.out.println("You have Selected StuffedNaan");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * StuffedNaan;

                    break;
				case 9:
                    System.out.println("You have Selected TawaPaneer");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * TawaPaneer;

                    break;

                case 10:
                    System.out.println("You have Selected KadalPaneer");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * KadalPaneer;

                    break;
					
				case 11:
                    System.out.println("You have Selected VegCurry");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * VegCurry;

                    break;
				
				case 12:
                    System.out.println("You have Selected SambarRice");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * SambarRice;

                    break;
				case 13:
                    System.out.println("You have Selected RasamRice");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * RasamRice;

                    break;

                case 14:
                    System.out.println("You have Selected CurdRice");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * CurdRice;

                    break;
					
				case 15:
                    System.out.println("You have Selected Pulav");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * Pulav;

                    break;
                case 16:System.out.println("Thanks for ordering from Geetham . Hope our food makes you happy just like our service.");
			System.exit(0);
			break;

                default:System.out.println("Incorrect input!!! Please re-enter choice from ");
                    
            }
			}
	}

	public  void MuruganIdli()
	{
		System.out.println("**********************MENU*********************");
		System.out.println("***********************************************");
		System.out.println("1.  IDLI                                   19/-");
		System.out.println("2.  PONGAL                                 40/-");
		System.out.println("3.  PODI IDLY                              32/-");
		System.out.println("4.  MYSORE DOSAI                          100/-");
		System.out.println("5.  CHETTINAD MASALA DOSAI                150/-");
		System.out.println("6.  SWEET PONGAL                           55/-");
		System.out.println("7.  VADA KARI                              29/-");
		System.out.println("8.  MEDHU VADAI                            32/-");
		System.out.println("9.  SAMBAR VADAI                           65/-");
		System.out.println("10. RAVA DOSAI                            100/-");
		System.out.println("11.  Exit                                      ");
        System.out.println("===============================================");
        System.out.println("      What Do you Want to Order Today??        ");
		System.out.println("===============================================");
		while (true)
			{
            System.out.print("Enter Your Choice ");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("You have Selected Idli");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * Idli;

                    break;

                case 2:
                    System.out.println("You have Selected  Pongal");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * Pongal;

                    break;

                case 3:
                    System.out.println("You have Selected PodiIdli");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * PodiIdli;

                    break;
                case 4:
                    System.out.println("You have Selected MysoreDosai");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * MysoreDosai;

                    break;
                case 5:
                    System.out.println("You have Selected ChettinadMasalaDosai");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * ChettinadMasalaDosai;

                    break;

                case 6:
                    System.out.println("You have Selected SweetPongal");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * SweetPongal;

                    break;

                case 7:
                    System.out.println("You have Selected VadaKari");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * VadaKari;

                    break;
					
				case 8:
                    System.out.println("You have Selected MedhuVadai");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * MedhuVadai;

                    break;
				
				case 9:
                    System.out.println("You have Selected SamabarVadai");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * SamabarVadai;

                    break;
					
				case 10:
                    System.out.println("You have Selected RavaDosai");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * RavaDosai;

                    break;	

                case 11:System.out.println("Thanks for ordering from Murugan Idli. Hope our food makes you happy just like our service.");
			System.exit(0);
			break;

                default:System.out.println("Incorrect input!!! Please re-enter choice from ");
                    
            }
			}
		}

	public void PizzaHut()
	{
		System.out.println("*********************MENU********************");
		System.out.println("*********************************************");
		System.out.println("1.  VEG DELIHGHT                        279/-");
		System.out.println("2.  MARGHERITA                          150/-");
		System.out.println("3.  TANDOORI PANEER                     256/-");
		System.out.println("4.  CORN & CHEESE                       256/-");
		System.out.println("5.  CHICKEN SAUSAGE                     350/-");
		System.out.println("6.  CHICKEN PEPPORONI                   390/-");
		System.out.println("7.  GARLIC BREAD                        120/-");
		System.out.println("8.  CHOCO LAVA                          100/-");
		System.out.println("9.  Exit                                     ");
        System.out.println("=============================================");
        System.out.println("      What Do you Want to Order Today??      ");
		System.out.println("=============================================");
		while (true)
			{
            System.out.print("Enter Your Choice ");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("You have Selected VEG DELIGHT");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * VegDelight;

                    break;

                case 2:
                    System.out.println("You have Selected  MARGHERITA");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * Margherita;

                    break;

                case 3:
                    System.out.println("You have Selected TANDOORI PANEER");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * TandooriPaneer;

                    break;
                case 4:
                    System.out.println("You have Selected CORN & CHEESE");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * CornCheese;

                    break;
                case 5:
                    System.out.println("You have Selected Chicken Sausage");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * ChickenSausage;

                    break;

                case 6:
                    System.out.println("You have Selected ChickenPepperoni");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * ChickenPepperoni;

                    break;

                case 7:
                    System.out.println("You have Selected GarlicBread");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * GarlicBread;

                    break;
					
				case 8:
                    System.out.println("You have Selected ChocoLava");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * ChocoLava;

                    break;

                case 9:System.out.println("Thanks for ordering from PizzaHut. Hope our food makes you happy just like our service.");
			System.exit(0);
			break;

                default:System.out.println("Incorrect input!!! Please re-enter choice from ");
                    
            }
			}
			
	}

	public void Zaitoon()
	{
		System.out.println("**********************MENU*********************");
		System.out.println("***********************************************");
		System.out.println("                      SOUP                     ");
		System.out.println("1.  TOMATO SOUP                           100/-");
		System.out.println("2.  MASHROOM SOUP                         140/-");
		System.out.println("3.  CORN SOUP                             100/-");
		System.out.println("                      RICE                     ");
		System.out.println("4.  KOZIDAJAJ                             220/-");
		System.out.println("5.  RAAN BIRIYANI                         280/-");
		System.out.println("6.  CHICKEN NOODLES                       180/-");
		System.out.println("                 INDIAN BREADS                 ");
		System.out.println("7.  KOTHU PARATHA                         280/-");
		System.out.println("8.  PARATHA                              100/-");
		System.out.println("9.  ROTI                                  65/-");
		System.out.println("                      GRAVY                    ");
		System.out.println("10.  FISH CURRY                           320/-");
		System.out.println("11.  PRAWN MASALA                         290/-");
		System.out.println("12.  EGG MASALA                           190/-");
		System.out.println("                     STARTERS                  ");
		System.out.println("13.  BBQ KEBAB                            360/-");
		System.out.println("14.  LAHAM RIYESH                         350/-");
		System.out.println("15.  FISH FINGER                          390/-");
		System.out.println("16.  Exit                                      ");
        System.out.println("===============================================");
        System.out.println("      What Do you Want to Order Today??        ");		
        System.out.println("===============================================");
		
		while (true)
			{
            System.out.print("Enter Your Choice ");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("You have Selected TomatoSoup");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * TomatoSoup;

                    break;

                case 2:
                    System.out.println("You have Selected MashroomSoup");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * MashroomSoup;

                    break;
				case 3:
                    System.out.println("You have Selected CornSoup");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * CornSoup;

                    break;
                case 4:
                    System.out.println("You have Selected KoziDajaj");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * KoziDajaj;

                    break;
                case 5:
                    System.out.println("You have Selected RaanBiriyani ");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * RaanBiriyani;

                    break;
                case 6:
                    System.out.println("You have Selected ChickenNoodles");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * ChickenNoodles;

                    break;

                case 7:
                    System.out.println("You have Selected KothuParatha");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * KothuParatha;

                    break;

                case 8:
                    System.out.println("You have Selected Paratha");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * Paratha;

                    break;
					
				case 9:
                    System.out.println("You have Selected Roti");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * Roti;

                    break;
				case 10:
                    System.out.println("You have Selected FishCurry");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * FishCurry;

                    break;

                case 11:
                    System.out.println("You have Selected Prawnmasala");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * Prawnmasala;

                    break;
					
				case 12:
                    System.out.println("You have Selected EggMasala");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * EggMasala;

                    break;
				
				case 13:
                    System.out.println("You have Selected BBQKebab");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * BBQKebab;

                    break;
				case 14:
                    System.out.println("You have Selected LahamRiyesh");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * LahamRiyesh;

                    break;

                case 15:
                    System.out.println("You have Selected  FishFinger");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * FishFinger;

                    break;
			
                case 16:System.out.println("Thanks for ordering from Zaitoon . Hope our food makes you happy just like our service.");
			System.exit(0);
			break;

                default:System.out.println("Incorrect input!!! Please re-enter choice from ");
                    
            }
			}
	}
	public void HydrebadBiriyani()
	{
		System.out.println("*********************MENU********************");
		System.out.println("*********************************************");
		System.out.println("1.  MUTTON BIRIYANI                     260/-");
		System.out.println("2.  CHICKEN BIRIYANI                    190/-");
		System.out.println("3.  KUSHKA                              150/-");
		System.out.println("4.  TANDOORI                            260/-");
		System.out.println("5.  GRILL CHICKEN                       360/-");
		System.out.println("6.  Exit                                     ");
        System.out.println("=============================================");
        System.out.println("      What Do you Want to Order Today??      ");
	    System.out.println("=============================================");	
		while (true)
			{
            System.out.print("Enter Your Choice ");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("You have Selected MuttonBiriyani");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * MuttonBiriyani;

                    break;

                case 2:
                    System.out.println("You have Selected  ChickenBiriyani");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * ChickenBiriyani;

                    break;

                case 3:
                    System.out.println("You have Selected Kushka");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * Kushka;

                    break;
                case 4:
                    System.out.println("You have Selected Tandoori");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * Tandoori;

                    break;
                case 5:
                    System.out.println("You have Selected GrillChicken");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * GrillChicken;

                    break;
					
                case 6:System.out.println("Thanks for ordering from Hydrebad Biriyani. Hope our food makes you happy just like our service.");
			System.exit(0);
			break;

                default:System.out.println("Incorrect input!!! Please re-enter choice from ");
                    
            }
			}
	}

	public void LesAmis()
	{
		System.out.println("*******************MENU********************");
		System.out.println("*******************************************");
		System.out.println("               ICE CREAM(PRICE 90/-)       ");
		System.out.println("1.  COTTON CANDY                           ");
		System.out.println("2.  OREO&FUDGE                             ");
		System.out.println("3.  SALTED CARAMEL                         ");
		System.out.println("4.  VANILLA CRUMBIE                        ");
		System.out.println("5.  ROASTED ALMOND                         ");
		System.out.println("6.  COOKIE CRUMBLE                         ");
		System.out.println("               TOPPINGS(PRICE 19/-)        ");
		System.out.println("7.  CARAMEL SAUCE                         ");
		System.out.println("8.  CHOCOCHIPS                            ");
		System.out.println("9.  Exit                                  ");
        System.out.println("===========================================");
        System.out.println("     What Do you Want to Order Today?? 	   ");
		System.out.println("===========================================");
		
		while (true)
			{
            System.out.print("Enter Your Choice ");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("You have Selected CottonCandy");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * CottonCandy;

                    break;
                case 2:
                    System.out.println("You have Selected Oreofudge");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * Oreofudge;

                    break;
                case 3:
                    System.out.println("You have Selected SaltedCaramel");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * SaltedCaramel;

                    break;
                case 4:
                    System.out.println("You have Selected VanillaCrumbie");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * VanillaCrumbie;

                    break;
                case 5:
                    System.out.println("You have Selected RoastedAlmond");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * RoastedAlmond;

                    break;

                case 6:
                    System.out.println("You have Selected CookieCrumble");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity : ");
                    quantity = sc.nextInt();
                    total = total + quantity * CookieCrumble;

                    break;

                case 7:
                    System.out.println("You have Selected CaramelSauce");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * CaramelSauce;

                    break;
					
				case 8:
                    System.out.println("You have Selected ChocoChips");
                    System.out.println();
                    System.out.println("Enter the desiered Quantity");
                    quantity = sc.nextInt();
                    total = total + quantity * ChocoChips;

                    break;

                case 9:System.out.println("Thanks for ordering from Les Amis . Hope our food makes you happy just like our service.");
			System.exit(0);
			break;

                default:System.out.println("Incorrect input!!! Please re-enter choice from ");        
            }
			}
	}
}
