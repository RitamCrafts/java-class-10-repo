import java.util.*;
class Crypt
{
	 char a[]=new char[26];
	 String c[]={"0","0.1","0.2","0.3","0.4","0.5","0.6","0.7","0.8","0.9","00","0.01","0.02","0.03","0.04","0.05","0.06","0.07","0.08","0.09","000","0.001","0.002","0.003","0.004","0.005"};
	 Crypt()
	 {
	 	for(int i=65;i<=90;i++)
	 		a[i-65]=(char)i;
	 }
	 String encrypt(String s,int sh)
	 {
	 	String sn="";
	 	char ch;
	 	int i;
		s=s.trim();
	 	s=s.toUpperCase();
	 	for(i=0; i<s.length();i++)
	 	{
	 		ch=s.charAt(i);
	 		if(ch==' ')
	 			sn=sn+"* ";
	 		else if(!Character.isLetter(ch))
	 			sn=sn+ch+" ";
	 		else
	 		{
	 			if(((sh+(int)ch)<=90)&&((sh+(int)ch)>=65))
	 				sn=sn+c[(int)ch-65+sh]+" ";
	 			else if(!((sh+(int)ch)<=90))
	 				sn=sn+c[(int)ch-65+sh-26]+" ";
	 			else if(!((sh+(int)ch)>=65))
	 				sn=sn+c[(int)ch-65+sh+26]+" ";
	 		}
	 	}
	 	if(sh>0)
	 		sn=sn+"-"+Math.abs(sh);
	 	if(sh<0)
	 		sn=sn+"+"+Math.abs(sh);
	 	if(sh==0)
	 		sn=sn+"+0";
	 	return sn;
	 }
	 String decrypt(String s)
	 {
	 	int sh=0;
	 	String sn="",s1="";
	 	char ch;
	 	int i,j;
		s=s.trim();
		sh=Integer.parseInt(s.substring(s.lastIndexOf(' ')+1));
		s=s.substring(0,s.lastIndexOf(' ')+1);
	 	for(i=0; i<s.length();i++)
	 	{
	 		ch=s.charAt(i);
	 		if(ch!=' ')
	 			s1=s1+ch;
	 		else
	 		{
	 			char ch2=s1.charAt(0);
	 			if(s1.equals("*"))
	 				sn=sn+" ";
	 			else if(!(Character.isDigit(ch2)))
	 				sn=sn+s1.charAt(0);
	 			else if(Integer.parseInt((""+ch2))>=1)
	 				sn=sn+s1.charAt(0);
	 			else
	 			{
	 				for(j=0;j<c.length;j++)
	 				{
	 					if(c[j].equals(s1))
	 					{
	 						if(((j+sh)<=25)&&((j+sh)>=0))
	 							sn=sn+a[j+sh];
	 						else if((j+sh)>25)
	 							sn=sn+a[j+sh-26];
	 						else if((j+sh)<0)
	 							sn=sn+a[j+sh+26];
	 					}
	 				}
	 			}
	 			s1="";
	 		}		
	 	}
	 	return sn;
	 }
	 public static void main(String[] args) 
	 {
	 	Crypt ob=new Crypt();
	 	char a[]=new char[26];
	 	int i=0;
	 	String s;
	 	int sh;
	 	Scanner in=new Scanner(System.in);
	 	System.out.print("Enter 1 to encript, enter 2 to decript:");
	 	int op=in.nextInt();
	 	in.nextLine();
	 	switch(op)
	 	{
	 		case 1:
	 			System.out.print("Enter plain text:");
	 			s=in.nextLine();	
	 			System.out.print("Enter shift:");
	 			sh=in.nextInt();
	 			String sn=ob.encrypt(s,sh);
	 			System.out.print("Cipher text:"+sn);
	 			break;
	 		case 2:
	 			System.out.print("Enter cipher text:");
	 			s=in.nextLine();
	 			sn=ob.decrypt(s);
	 			System.out.print("Plain text:\n"+sn);
	 			break;
	 		default:
	 			System.out.print("!Invalid choice!");
	 	}
	 }
}