import java.util.*;
class CuperAncote
{
	public static void main(String args[])
	{
		Scanner in=new Scanner(System.in);
		System.out.print("Enter a string:");
		String s1=in.nextLine(),s2="";
		s1=s1.trim();
		int n=s1.length(),i;
		for(i=0;i<n;i++)
		{
			int a=s1.charAt(i);
			if(!Character.isLetterOrDigit(a))
			{
				s2=s2+(char)a;
			}
			else if(Character.isLetter(a))
			{
				if(a>95)
					a=(a-32);
				else
					a=(a+32);
				if(a>95)
					s2=s2+(char)(96+(26-(a-97)));
				else
					s2=s2+(char)(64+(26-(a-65)));
			}
			else if(Character.isDigit(a))
			{
				if(a==48)
				{		
					s2=s2+(char)a;
					continue;
				}
				s2=s2+(char)(48+(10-(a-48)));
			}
		}
		System.out.print(s2);
	}
}