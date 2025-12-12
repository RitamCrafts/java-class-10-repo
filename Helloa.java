import java.util.Scanner;
class CharTypeCount
{
	public static void main(String args[])
	{
		Scanner in=new Scanner(System.in);
		int i,n,a=0,d=0,c=0;
		char ch;
		System.out.print("Enter a sentence(It should end with punctuation):");
		String s=in.nextLine();
		s=s.trim();
		n=s.length();
		if(s.endsWith("?")||s.endsWith(".")||s.endsWith("!"))
		{
			for(i=0;i<n;i++)
			{
				ch=s.charAt(i);
				if(Character.isLetter(ch))
					a++;
				if(Character.isDigit(ch))
					d++;
				if(!(Character.isLetterOrDigit(ch)))
					c++;
			}
			System.out.println("No. of alphabets = "+a);
			System.out.println("No. of digits = "+d);
			System.out.println("No. of special characters = "+c);
		}
		else
			System.out.print("!Incorrect Sentence!");
	}
}