import java.util.Scanner;
class NFAb
{
     public static void main(String args[])
     {
        Scanner in= new Scanner(System.in);
        int n,i,j,k,l=0,sp,op;
        System.out.print("Enter 1 for a specfic no. and 2 for infinity:-");
        op=in.nextInt();
        switch(op)
        {
            case 1:
            System.out.print("Enter a no.:-");
            n=in.nextInt();
            sp=n-1;
            for(i=1;i<=n;i++)
            {
                for(k=1;k<=sp;k++)
                    System.out.print(" ");
                sp--;
                for(j=1;j<=i;j++)
                    System.out.print(((char)(((int)(Math.random()*26))+65)) + " ");
                System.out.println();
            }
            break;

            case 2:
            sp=5-1;
            for(i=1;;i++)
            {
                for(k=1;k<=sp;k++)
                    System.out.print(" ");
                sp--;
                for(j=1;j<=i;j++)
                    System.out.print(((char)(((int)(Math.random()*26))+65)) + " ");
                System.out.println();
            }

            default:System.out.print("!!!Wrong Entry!!!");
        }
    }
}