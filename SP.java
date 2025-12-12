import java.util.*;
class SP
{
	public static void main(String args[])
	{
		Scanner in=new Scanner(System.in);
		System.out.print("Enter a string:");
		String s=in.nextLine();
		s=s.trim();
		int n=s.length();
		String s1=s.substring(1,(n-1)),s2="",sr="";
		for(int i=0;i<(n-2);i++)
		{
			s2=s1.charAt(i)+s2;
		}
		for(int i=0;i<n;i++)
		{
			sr=s.charAt(i)+sr;
		}
		System.out.println(s);
		for(int i=0;i<(n-2);i++)
		{
			System.out.print(s1.charAt(i));
			for(int j=0;j<(n-2);j++)
			{
				System.out.print(" ");
			}
			System.out.println(s2.charAt(i));
		}
		System.out.println(sr);
	}
}