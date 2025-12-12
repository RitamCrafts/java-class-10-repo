import java.util.Scanner;
class Rhombus
{
     public static void main(String args[])
     {
        Scanner in= new Scanner(System.in);
        int n,i,j,k,l=0,sp;
        System.out.print("Enter a no.(Giving more than 40 might cause deflection of rhombus):-");
        n=in.nextInt();
        sp=n-1;
        for(i=1;i<=n;i++)
        {
            for(k=1;k<=sp;k++)
                System.out.print(" ");
            sp--;
            System.out.print("/");
            for(k=1;k<=l;k++)
                System.out.print(" ");
            l+=2;
            System.out.print("\\");
            System.out.println();
        }
        sp=0;l-=2;
        for(i=n;i>=1;i--)
        {
            for(k=1;k<=sp;k++)
                System.out.print(" ");
            sp++;
            System.out.print("\\");
            for(k=1;k<=l;k++)
                System.out.print(" ");
            l-=2;
            System.out.print("/");
            System.out.println();
        }
    }
}