import java.util.Scanner;

class Nestfor {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        int n, i, j, k, l, sp, m;
        System.out.print("Enter a no.:-");
        n = in.nextInt();
        String[] strings = new String[n];  // Array to store strings
        System.out.println("Enter " + n + " strings:");
        for (i = 0; i < n; i++) {
            strings[i] = in.next();
        }
        sp = n - 1;
        for (i = 0; i < n; i++) {
            for (k = 0; k < sp; k++) {
                System.out.print(" ");
            }
            sp--;
            System.out.print("  ");
            for (j = i; j >= 0; j--) {
                System.out.print(strings[j]);
            }
            for (l = 1; l <= i; l++) {
                System.out.print(strings[l]);
            }
            System.out.println();
        }
        sp = 1;
        for (i = n - 2; i >= 0; i--) {
            for (k = 0; k < sp; k++) {
                System.out.print("\t\t");
            }
            sp++;
            System.out.print("  ");
            for (j = i; j >= 0; j--) {
                System.out.print(strings[j]+"\t\t");
            }
            for (l = 1; l <= i; l++) {
                System.out.print(strings[l]+"\t\t");
            }
            System.out.println();
        }
    }
}
