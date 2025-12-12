//FAILED
import java.util.*;
class gs
{
	boolean school,office,market;
	double schoolDistance,marketDistance,officeDistance,maxDist;
	static double constant;
	static gs block[];
	static int totalBlocks;
	gs(boolean school, boolean office, boolean market)
	{
		this.school=school;
		this.office=office;
		this.market=market;
		schoolDistance=9999999;
		marketDistance=9999999;
		officeDistance=9999999;
		constant=9999999;
		if(school==true)
			schoolDistance=0;
		if(office==true)
			officeDistance=0;
		if(market==true)
			marketDistance=0;
		
	}
	static void input()
	{
		Scanner in=new Scanner(System.in);
		int i=0;
		System.out.print("Enter total no. of blocks:-");
		int totalBlocks=in.nextInt();
		block=new gs[totalBlocks];
		for(i=0;i<totalBlocks;i++)
		{
			System.out.println("\nEnter status of school, office, market for block "+(i+1));
			block[i]=new gs(in.nextBoolean(),in.nextBoolean(),in.nextBoolean());
		}
		constant=totalBlocks;
		for(i=0;i<totalBlocks;i++)
			block[i].calculate(i);
	}
	
	void calculate(int i)
	{
    	int j = 0, c = 0;
    	schoolDistance = constant;
    	marketDistance = constant;
    	officeDistance = constant;
    	for (j = i; j < totalBlocks; j++) 
    	{
    	    if (block[j].school) 
    	    {
    	        schoolDistance = j - i;
    	        break;
    	    }
    	}
    	for (j = i; j < totalBlocks; j++) 
    	{
    	    if (block[j].market) 
    	    {
    	        marketDistance = j - i;
    	        break;
    	    }
    	}
    	for (j = i; j < totalBlocks; j++) 
    	{
    	    if (block[j].office) 
    	    {
    	        officeDistance = j - i;
    	        break;
    	    }
    	}
    	for (j = i; j >= 0; j--) 
    	{
    	    if (block[j].school) 
    	    {
    	        schoolDistance = Math.min(schoolDistance, i - j);
    	        break;
    	    }
    	}
    	for (j = i; j >= 0; j--) 
    	{
    	    if (block[j].market) 
    	    {
    	        marketDistance = Math.min(marketDistance, i - j);
    	        break;
    	    }
    	}
    	for (j = i; j >= 0; j--) 
    	{
    	    if (block[j].office) 
    	    {
    	        officeDistance = Math.min(officeDistance, i - j);
    	        break;
    	    }
	    }
    	maxDist = Math.max(schoolDistance, Math.max(marketDistance, officeDistance));
	}
	static void check()
	{
		int i=0;
		double min=constant;
		System.out.print("Blocks with position(s) ");
		for(i=0;i<block.length;i++)
		{
			if(min>block[i].maxDist)
				min=block[i].maxDist;
		}
		for(i=0;i<block.length;i++)
		{
			if(min==block[i].maxDist)
				System.out.print(i+1+",");
		}
		System.out.print("\b are suitable.");
	}
	public static void main(String[] args)
	{
		input();
		check();
	}
}