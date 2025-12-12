import java.util.*;
class Kalqlator
{
	public static void main(String[] args)
	{
		Scanner in=new Scanner(System.in);
		String s="";
		System.out.println("Enter equation to be calculated(brackets are ignored):-");
		s=in.nextLine();
		Kalqlator ob=new Kalqlator();
		double d=ob.equation(s);
		System.out.print(d);
	}
	public double equation(String s)
	{
		double r=0.0,result=0.0;
		String s2="";
		String s3="";
		int i,j,cd=0,ci=0,cp=0,cm=0,cs=0,cr=0,x=0;
		s=s.replaceAll("x","*");
		s=s.replaceAll("X","*");
		s=s.replaceAll("_","-");
		s=s.replaceAll("="," ");

		for(i=0;i<(s.length());i++)
		{
			if((s.charAt(i))=='/')
				cd++;
			if((s.charAt(i))=='*')
				ci++;
			if((s.charAt(i))=='+')
				cp++;
			if((s.charAt(i))=='-')
				cm++;
		}
		cs=(cd+ci+cp+cm);
		String str[]=new String[(cs+1)];
		double a[]=new double[(cs+1)];
		char ch[]=new char[cs];
		for(i=0;i<(cs+1);i++)
		{
			str[i]="";
		}
		for(i=0;i<(s.length());i++)
		{
			if((s.charAt(i))==' ')
				continue;
			if((s.charAt(i))=='/')
			{
				ch[cr]='/';
				cr++;
				continue;
			}
			if((s.charAt(i))=='*')
			{
				ch[cr]='*';
				cr++;
				continue;
			}
			if((s.charAt(i))=='+')
			{
				ch[cr]='+';
				cr++;
				continue;
			}
			if((s.charAt(i))=='-')
			{
				ch[cr]='-';
				cr++;
				continue;
			}
			str[cr]=str[cr]+(s.charAt(i));
		}
		for(i=0;i<(cs+1);i++)
		{
			a[i]=Double.parseDouble(str[i]);
		}

		if((cd+ci)>0)
		{
			for(i=1;i<=(cd+ci);i++)
			{
				for(j=0;j<cs;j++)
				{
					if((ch[j]=='/')||(ch[j]=='*'))
					{
						x=j;
						break;
					}
				}
				if(ch[x]=='/')
					r=(double)a[x]/a[x+1];
				if(ch[x]=='*')
					r=(double)a[x]*a[x+1];
				a[x]=r;
				a[x+1]=0.0;
				for(j=0;j<(cs+1-1);j++)
					if(j>=(x+1))
						a[j]=a[j+1];
				for(j=0;j<(cs-1);j++)
					if(j>=x)
						ch[j]=ch[j+1];
			}
		}

		if((cp+cm)>0)
		{
			for(i=1;i<=(cp+cm);i++)
			{
				for(j=0;j<cs;j++)
				{
					if((ch[j]=='+')||(ch[j]=='-'))
					{
						x=j;
						break;
					}
				}
				if(ch[x]=='+')
					r=(double)a[x]+a[x+1];
				if(ch[x]=='-')
					r=(double)a[x]-a[x+1];
				a[x]=r;
				a[x+1]=0.0;
				for(j=0;j<(cs+1-1);j++)
					if(j>=(x+1))
						a[j]=a[j+1];
				for(j=0;j<(cs-1);j++)
					if(j>=x)
						ch[j]=ch[j+1];
			}
		}
		result=a[0];
		return result;
	}
}