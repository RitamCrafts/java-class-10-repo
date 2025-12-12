class MyValue
{
	int a;
	int b;
}
class CallByValue
{
	public static void main(String args[])
	{
		MyValue obj = new MyValue();
		obj.a = 4;
		obj.b = 5;
		System.out.println("a = " + obj.a);
		System.out.println("b = " + obj.b);
		swap(obj); //original object is sent
		System.out.println("a = " + obj.a);
		System.out.println("b = " + obj.b);
	}
	public static void swap(MyValue x)
	{
		int temp = x.a;
		x.a = x.b;
		x.b = temp;
	}
}