class CM
{
	public static double squrta(double c)
	{
		return (c-(int)c);
	}
	public static int squrt(int n,int x)
	{
		double c=Math.pow(n,(x/2));
		double d=Math.floor(c);
		double e=Math.ceil(c);
		if(d==e)
			return ((int)c);
		double z=sqrta(c);
		return z;
	}
	public static void main(String args[])
	{
		int n=625,x=4;squrt(n,x);
		System.out.print(n+" "+x);
	}
}