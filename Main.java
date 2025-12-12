class Main
{
	public static void main(String[] args)
	{
		Parent ob;
		ob=new Child1();
		System.out.print(ob.a);
	}
}
class Parent
{
	static int a;
	Parent()
	{
		a=24;
	}
}
class Child1 extends Parent
{
	int a=45;
}
class Child2 extends Parent
{
	int a=65;
}