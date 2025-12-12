import java.util.Scanner;
class Hello
{
	public static void main(String args[])
	{
		Scanner in=new Scanner(System.in);
		String n[]=new String[10];
		int a[]=new int[10];
		int i,h,l;
		for(i=0;i<10;i++)
		{
			System.out.println("Enter name and marks of student "+(i+1)+":");
			n[i]=in.nextLine();
			a[i]=Integer.parseInt(in.nextLine());
		}
		h=l=a[0];
		for(i=1;i<10;i++)
		{
			if(h<a[i])
				h=a[i];
			if(l>a[i])
				l=a[i];
		}
		System.out.println("\nStudent(s) with highest marks-");
		for(i=0;i<10;i++)
		{
			if(h==a[i])
				System.out.println("\t"+n[i]+" got "+a[i]+" marks.");
		}
		System.out.println("\nStudent(s) with lowest marks-");
		for(i=0;i<10;i++)
		{
			if(l==a[i])
				System.out.println("\t"+n[i]+" got "+a[i]+" marks.");
		}
	}
}