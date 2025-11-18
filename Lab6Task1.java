import java.util.*;

public class Lab6Task1{
	public static void main(String[] args){
	Scanner console = new Scanner(System.in);
	int max = 0;
	int number;
	int count = 1;
	int index = 0;
	
	while (true){
	  number = console.nextInt();
	  
	  if(number == 0){
	    break;
	  }

	  if (max < number){
	    max = number;
	    index = count;
	  }

	  count++;
	}

	System.out.println(index);
	console.close();
    }
}