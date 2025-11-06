import java.util.Scanner;

public class SquareRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int sqrt = getSqrRoot(n);

        if(sqrt == -1) {
            System.out.println("No square root");
        } else {
            System.out.println(sqrt);
        }
    }

    private static int getSqrRoot(int n) {
        long sqr = 0;
        int sqrt = 0;

        if(n <= 0) {
            return -1;
        }
        while(sqr <= n) {
            sqrt++;
            sqr = (long)sqrt * (long)sqrt;
        }

        return sqrt - 1;
    }
}
