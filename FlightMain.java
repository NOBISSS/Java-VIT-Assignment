import java.util.Scanner;
class Flight{
	boolean planSeat[]=new boolean[11];
	//boolean Plan2Seat[]=new boolean[11];
	String pgName[]=new String[11];
	//String P2_pg_name[]=new String[11];
	 int classCount=0;
	 int economicCount=0;

	Flight(){
		for(int i=1;i<11;i++){
			planSeat[i]=false;
		}
	}

	 public void BookSeat(){
		if(checkingSeatStatus()){
			
		}else{
			
		}

	 }

	 public boolean checkingSeatStatus(){
		if(classCount>=5 && economicCount>=5){
			System.out.println("Flight 1 all Seat are reserved");
			return false;
		}else{
			return true;
		}
	 } 
}

class FlightMain{
	//object Initialized
	static Flight f1=new Flight();
	static Flight f2=new Flight();
	static Flight flight;
	//variables
		static Scanner sc=new Scanner(System.in);
		static int mainChoice=1;
		static int flightChoice=1;
		static int sectionChoice=1;
		static int flightChoosed=0;
		static void flightMenuchoice(){
			System.out.println("Choose Flight No");
			System.out.println("Flight No 1");
			System.out.println("Flight No 2");
			System.out.println("press 3 to Back to the Main Menu");
			System.out.println("Enter Choice (Press 1 for No1 and 2 for No2)");
		}

		static void bookingFlight(){
			while(flightChoice>=1 && flightChoice<=3){
				flightMenuchoice();
				flightChoice=sc.nextInt();
				switch(flightChoice){
					case 1:flightSeatBook(1);break;
					case 2:flightSeatBook(2);break;
					case 3:return;
					default:System.out.println("Please Enter Valid Choice");
				}
			}
		}

		static void flightSeatBook(int i){
			
			if(i==1){
				flight=f1;
			}else{
				flight=f2;
			}
			while(sectionChoice>=1 && sectionChoice<=3){
				flightSeatSection();
				sectionChoice=sc.nextInt();
				switch(sectionChoice){
					case 1:flight.BookSeat();break;
					case 2:flight.BookSeat();break;
					case 3:return;
				}
			}
			System.out.println("Seat Booked!!");
		}

		//functions
		static void mainMenu(){
			System.out.println("Flight Booking Main Menu");
        	System.out.println("1.Book Flight");
        	System.out.println("2.Check Your Booked Seat Details");
        	System.out.println("3.Admin Login");
        	System.out.println("4.Exit");
			System.out.println("Enter Your Choice");
		}

		
		static void flightSeatSection(){
			System.out.println("Choose Section");
			System.out.println("Press 1 for Classic");
			System.out.println("Press 2 for Economic");
			System.out.println("Back to Flight Choosing Menu");
			System.out.println("Enter Choice");
		}
		
		public static void main(String args[]){
		
		//Initializing Scanner Object
		while(mainChoice>=1 && mainChoice<=4){
			mainMenu();
			mainChoice=sc.nextInt();
			switch(mainChoice){
				case 1:bookingFlight();break;
				//case 2:boardingPass();break;
				//case 3:adminView();break;
				case 4:mainChoice=0;
					System.out.println("Thank You!!");
				break;
				default:System.out.println("Please Enter Valid Choice");
			}
		}
        
	}
}