import java.util.Scanner;

public class Lab6Task2{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	int number;
	int count = 0;

	while (true){
	  number = input.nextInt();
	  
	  if (number == 0){
	    break;
	  }

	  if ( number % 2 == 0){
	    count++;
	  }

	}
	System.out.println(count);
	input.close();
	}
}	