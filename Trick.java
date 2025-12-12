class Trick
{
	int solve(String s)
	{
		String sn="";
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)!='#')
			{
				sn=sn+s.charAt(i);
				s=s.replace(s.charAt(i),'#');
			}
		}
		return sn.length();
	}
}