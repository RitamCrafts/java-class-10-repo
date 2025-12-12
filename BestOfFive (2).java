import java.util.*;
class BestOfFive
{
	double lit,lang,eng;
	double math;
	double comp;
	double hist,geog,sst;
	double phy,chem,bio,science;
	double second;
	double bof;
	void BOFsubjectTake()
	{
		Scanner in=new Scanner(System.in);
		System.out.print("Enter 1 to enter 10 subjects\nEnter 2 to enter 05 subjects\nEnter your choice:");
		int op=in.nextInt();
		switch(op)
		{
			case 1:
				System.out.println("Enter marks of the following subjects:-");
				System.out.print("Language=");
				lang=in.nextDouble();
				System.out.print("Literature=");
				lit=in.nextDouble();
				System.out.print("Computer=");
				comp=in.nextDouble();
				System.out.print("Mathematics=");
				math=in.nextDouble();
				System.out.print("Physics=");
				phy=in.nextDouble();
				System.out.print("Chemistry=");
				chem=in.nextDouble();
				System.out.print("Biology=");
				bio=in.nextDouble();
				System.out.print("History=");
				hist=in.nextDouble();
				System.out.print("Geography=");
				geog=in.nextDouble();
				System.out.print("Second Language=");
				second=in.nextDouble();
				eng=(lang+lit)/2.0;
				sst=(hist+geog)/2.0;
				science=(phy+chem+bio)/3.0;
				break;
			case 2:
				System.out.println("Enter marks of the following subjects:-");
				System.out.print("English=");
				eng=in.nextDouble();
				System.out.print("Computer=");
				comp=in.nextDouble();
				System.out.print("Science=");
				science=in.nextDouble();
				System.out.print("Mathematics=");
				math=in.nextDouble();
				System.out.print("Arts(history,civics,geogrphy)=");
				sst=in.nextDouble();
				System.out.print("Second Language=");
				second=in.nextDouble();
				break;
			default:
				System.out.println("Wrong case, terminating program...");
				System.exit(1);
		}
	}
	void BOFcalculate()
	{
		double total=eng+comp+science+math+sst+second;
		double minmarks=Math.min(comp,Math.min(science,Math.min(math,Math.min(sst,second))));
		bof=(total-minmarks)/5.0;
		System.out.println("\nBest of Five = "+bof);
		System.out.println("Subject rejected(only one is rejeted)-");
		if(comp==minmarks)
			System.out.println("Computer");
		if(sst==minmarks)
			System.out.println("Arts(history,civics,geogrphy)");
		if(math==minmarks)
			System.out.println("Mathematics");
		if(science==minmarks)
			System.out.println("Science");
		if(second==minmarks)
			System.out.println("Second Language");
	}
	public static void main(String args[])
	{
		BestOfFive student=new BestOfFive();
		student.BOFsubjectTake();
		student.BOFcalculate();
	}
}