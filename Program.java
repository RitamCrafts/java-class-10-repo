import java.util.Scanner;
class Program
{
	public static void main(String[] args)
	{
		Scanner in=new Scanner(System.in);
		int n,i,j,op;
		System.out.print("Enter 1 for infinity or 2 for a specific number:");
		op=in.nextInt();
		switch(op)
		{
			case 1:
			for(i=1;;i++)
			{
				for(j=1;j<=i;j++)
				{
					System.out.print((j*j)+" ");
				}
				System.out.println();
			}
			

			case 2:
			System.out.print("Enter a number:");
			n=in.nextInt();
			for(i=1;i<=n;i++)
			{
				for(j=1;j<=i;j++)
				{
					System.out.print((j*j)+" ");
				}
				System.out.println();
			}
			

			default:
			if(op!=2)
			System.out.println("Wrong choice");
		}
	}
}