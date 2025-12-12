import java.util.*;
class Hello
{
	public static void main(String[] args) 
	{
		 Hello ob=new Hello();
		 int i=0;
		 String s;
		 Scanner in=new Scanner(System.in);
		 System.out.print("Enter 1 to find character in a position, enter 2 to find all positions of a characters:");
	 	 int op=in.nextInt();
		 switch(op)
		 {
			case 1:
		 		System.out.print("Enter sentence:");
		 		s=in.nextLine();
		 		System.out.print("Enter position:");
		 		i=in.nextInt();
		 		i--;
		 		System.out.print(s.charAt(i));
		 		break;
		 }
	}	 
}
