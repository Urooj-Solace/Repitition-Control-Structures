import java.util.Scanner;

public class Lab6Task3{
	public static void main(String[] args){
	Scanner console = new Scanner(System.in);
	int number = console.nextInt();
	int previousNumber = 0;
	int count = 0;
	while (true){
	  number = console.nextInt();
	  if(number == 0){
	    break;
	  }
	  if (number > previousNumber){
	    count++;
	  }
	  previousNumber = number;
	}
	System.out.println(count);
	console.close();
	}
}