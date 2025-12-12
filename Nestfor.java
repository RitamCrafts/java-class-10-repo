import java.util.Scanner;
class Nestfor
{
 public static void main(String args[])
     {
        Scanner in= new Scanner(System.in);
        int n,i,j,k,l,sp,m;
        System.out.print("Enter a no.:-");
        n=in.nextInt();
        sp=n-1;
        for(i=1;i<=n;i++)
        {
            for(k=1;k<=sp;k++)
            {
                System.out.print(" ");
            }
            sp--;System.out.print("  ");
            for(j=i;j>=1;j--)
            {
                System.out.print(j);
            }
            for(l=2;l<=i;l++)
            {
                System.out.print(l);
            }
            System.out.println();
        }
        sp=1;
        for(i=(n-1);i>=1;i--)
        {
            for(k=1;k<=sp;k++)
            {
                System.out.print(" ");
            }
            sp++;System.out.print("  ");
            for(j=i;j>=1;j--)
            {
                System.out.print(j);
            }
            for(l=2;l<=i;l++)
            {
                System.out.print(l);
            }
            System.out.println();
        }
    }
}
