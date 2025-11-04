import java.util.Scanner;
import java.text.DecimalFormat;

public class HotelReservation{
	public static void main (String[]args){
		
		//creating an instance for the class
		Scanner kb = new Scanner(System.in);
		DecimalFormat formatter = new DecimalFormat ("#,###.00");
		//initializing 
		String sSingleroom="Single";
		String sDoubleroom="Double";
		String sUpwardsroom="DoubleUpwards";
				
		
		
		//Prompting the use to enter the hotel of their choice from the options given
		System.out.println("===================Hotel Reservation=================");
		System.out.print("Do you want to book us: ");
		char cAns = Character.toUpperCase(kb.next().charAt(0));
		
		 while (cAns != 'Y'){
System.out.println("Thank you");
		 }				 System.out.print("=======================Options========================\n\tA. Prince Hotel\n\tB. Sibongiseni Hotel\n\tC. Rea Hotel\n\n\tEnter your choice: ");
		char cChoice = Character.toUpperCase(kb.next().charAt(0));
		
		if (cChoice == 'A'){
			System.out.println("You chose Prince Hotel (5 star)");
			
			System.out.println("\t\tCosts\n\t>Single room \n\t>Double room \n\t>Sharing room from 3 upwards (Discount offered):  ");
			String sRoomChoice = kb.nextLine();
			kb.nextLine();
		
				if (sRoomChoice.equalsIgnoreCase(sSingleroom)){
					System.out.println("\tSingle room.");
					double rCostForExtraDay =3000 + 500;
                    System.out.println("You will pay 3000 for 2 days.\n\tExtra day "+formatter.format(rCostForExtraDay)+" Thank you.\n\tHope you enjoy.");					
				}else if (sRoomChoice.equalsIgnoreCase(sDoubleroom)){
					System.out.println("\tDouble room.");
					double rCostForExtraDay =2500 + 1000;
					System.out.println("You will pay 2500 for 2 days.\n\tExtra day "+formatter.format(rCostForExtraDay)+" Thank you.\n\tHope you enjoy.");
				}else if (sRoomChoice.equalsIgnoreCase(sUpwardsroom)){
					System.out.println("Room for more than 2 people.");
					double rCostForExtraDay =8000 + 2000;
					System.out.println("You will pay 8000 for 2 days.\n\tExtra day "+formatter.format(rCostForExtraDay)+" Thank you.\n\tHope you enjoy.");
				}else{
					System.out.println("No option for that");
				}System.out.print("Do you want to book us: ");
		           cAns = Character.toUpperCase(kb.next().charAt(0));
			}		
			
			
			
			
		 while (cAns != 'Y'){
			 System.out.println("Thank you");
			 	
		 } System.out.print("=======================Options========================\n\tA. Prince Hotel\n\tB. Sibongiseni Hotel\n\tC. Rea Hotel\n\n\tEnter your choice: ");
		 cChoice = Character.toUpperCase(kb.next().charAt(0));
		
		if (cChoice == 'B'){
			System.out.println("You chose Sibongiseni Hotel (3 star)");
			System.out.println("\t\tCosts\n\t>Single room R 5000 for 2 days\n\t>Sharing for 2 R 4500 for 2 days\n\t>Sharing room from 3 upwards R 7000 (Discount offered)\n\t:  ");
			String sRoomChoice = kb.nextLine();
			
				
				if (sRoomChoice.equalsIgnoreCase(sSingleroom)){
					System.out.println("\tSingle room.");
					double rCostForExtraDay =5000 + 500;
                    System.out.println("You will pay 5000 for 2 days.\n\tExtra day "+formatter.format(rCostForExtraDay)+" Thank you.\n\tHope you enjoy.");					
				}else if (sRoomChoice.equalsIgnoreCase(sDoubleroom)){
					System.out.println("\tDouble room.");
					double rCostForExtraDay =4500 + 1000;
					System.out.println("You will pay 4500 for 2 days.\n\tExtra day "+formatter.format(rCostForExtraDay)+" Thank you.\n\tHope you enjoy.");
				}else if (sRoomChoice.equalsIgnoreCase(sUpwardsroom)){
					System.out.println("Room for more than 2 people.");
					double rCostForExtraDay =7000 + 2000;
					System.out.println("You will pay 7000 for 2 days.\n\tExtra day "+formatter.format(rCostForExtraDay)+" Thank you.\n\tHope you enjoy.");
				} System.out.print("Do you want to book us: ");
		           cAns = Character.toUpperCase(kb.next().charAt(0));
			} 
			
			
			 
			
			
		
		while (cAns != 'Y'){
				 System.out.println("Thank you.");
		}System.out.print("=======================Options========================\n\tA. Prince Hotel\n\tB. Sibongiseni Hotel\n\tC. Rea Hotel\n\n\tEnter your choice: ");
		 cChoice = Character.toUpperCase(kb.next().charAt(0));
		
		if (cChoice == 'C'){
			System.out.println("You chose Rea Hotel (2 star)");
			System.out.println("\t\tCosts\n\t>Single room R 5000 for 2 days\n\t>Sharing for 2 R 4500 for 2 days\n\t>Sharing room from 3 upwards R 7000 (Discount offered)\n\t: ");
				String sRoomChoice = kb.nextLine();
			
			
				if (sRoomChoice.equalsIgnoreCase(sSingleroom)){
					System.out.println("\tSingle room.");
					double rCostForExtraDay =5000 + 500;
                    System.out.println("You will pay 5000 for 2 days.\n\tExtra day "+formatter.format(rCostForExtraDay)+" Thank you.\n\tHope you enjoy.");					
				}else if (sRoomChoice.equalsIgnoreCase(sDoubleroom)){
					System.out.println("\tDouble room.");
					double rCostForExtraDay =4500 + 1000;
					System.out.println("You will pay 4500 for 2 days.\n\tExtra day "+formatter.format(rCostForExtraDay)+" Thank you.\n\tHope you enjoy.");
				}else if (sRoomChoice.equalsIgnoreCase(sUpwardsroom)){
					System.out.println("Room for more than 2 people.");
					double rCostForExtraDay =7000 + 2000;
					System.out.println("You will pay 7000 for 2 days.\n\tExtra day "+formatter.format(rCostForExtraDay)+" Thank you.\n\tHope you enjoy.");
				} System.out.print("Do you want to book us: ");
		           cAns = Character.toUpperCase(kb.next().charAt(0));
			} 
			System.out.println("Thank you for booking us.");
			
			  
			
			
		
		
		
		
	}
}