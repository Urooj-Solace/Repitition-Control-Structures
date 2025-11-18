import java.util.*;

public class Lab6Task5{
	public static void main(String[] args){
	Scanner console = new Scanner(System.in);
	
	System.out.print("Enter the year : ");
	int year = console.nextInt();

	System.out.print("Enter first day of the year (1 = Sunday .... 7 = Saturday) : ");
	int firstday = console.nextInt();
	int monthDays = 0;
	int month;
	int jan = 31, feb = 28, mar = 31, apr = 30, may = 31, june = 30;
	int july = 31, aug = 31, sep = 30, oct = 31, nov = 30, dec = 31;
	
	if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0){
	  feb = 29;
	}

	for(month = 1; month <= 12; month++){
	switch (month){
		case 1:
		  System.out.println("\n\tJanuary " + year);
		  break;
		case 2:
		  System.out.println("\n\tFebruary " + year);
		  break;
		case 3:
		  System.out.println("\n\tMarch " + year);
		  break;
		case 4:
		  System.out.println("\n\tApril " + year);
		  break;
		case 5:
		  System.out.println("\n\tMay " + year);
		  break;
		case 6:
		  System.out.println("\n\tJune " + year);
		  break;
		case 7:
		  System.out.println("\n\tJuly " + year);
		  break;
		case 8:
		  System.out.println("\n\tAugust " + year);
		  break;
		case 9:
		  System.out.println("\n\tSeptember " + year);
		  break;
		case 10:
		  System.out.println("\n\tOctober " + year);
		  break;
		case 11:
		  System.out.println("\n\tNovember " + year);
		  break;
		case 12:
		  System.out.println("\n\tDecember " + year);
		  break;
	   }
	System.out.println("________________________________");
	System.out.println(" Sun Mon Tue Wed Thu Fri Sat"); 

	if (month == 1)
	  monthDays = jan;
	else if (month == 2)
	  monthDays = feb;
	else if (month == 3)
	  monthDays = mar;
	else if (month == 4)
	  monthDays = apr;
	else if (month == 5)
	  monthDays = may;
	else if (month == 6)
	  monthDays = june;
	else if (month == 7)
	  monthDays = july;
	else if (month == 8)
	  monthDays = aug;
	else if (month == 9)
	  monthDays = sep;
	else if (month == 10)
	  monthDays = oct;
	else if (month == 11)
	  monthDays = nov;
	else if (month == 12)
	  monthDays = dec;

	
	for(int space = 1 ; space < firstday ; space++) {
            System.out.print("    ");
	}

	for(int day = 1 ; day <= monthDays ; day++) {
	  System.out.printf("%4d", day);

	    if ((firstday + day - 1) % 7 == 0) {
              System.out.println();
            }
	 }

	System.out.println();

	firstday = (firstday + monthDays) % 7;
          if (firstday == 0) {
          firstday = 7;
        }
	}
	console.close();
	}
}
		