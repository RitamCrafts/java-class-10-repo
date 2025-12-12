/*Home Work: Write a program to input the values of n and r as integers.
Calculate and display the result of nCr.
The formula is n! / ((n - r)! * r!)

Comments
Upload Assignment*/
import java.util.Scanner;
class nCr_math
{
	public static double Fact(double num)
	{
		int i=1; double numf=1;
		while(i<=num)
		{
			numf=numf*i;
			i++;
		}
		return numf;
	}
	public static void main(String args[])
	{
		Scanner in = new Scanner(System.in);
		double n,r,nCr;
		System.out.println("Enter n and r respectively:");
		n=in.nextDouble();r=in.nextDouble();
		nCr=Fact(n)/(Fact(n-r)*Fact(r));
		System.out.print(nCr);
	}
}
