import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
//        // Task A
//        Scanner s = new Scanner(System.in);
//        double discount = s.nextDouble();
//        double price = s.nextDouble();
//        Sale sale = new Sale(price, discount);
//        System.out.printf("%.2f\n", sale.priceBeforeDiscount());

// ---------------------------------------------------------------
//        // Task B
//
//        Scanner b = new Scanner(System.in);
//
//        long a = b.nextLong();
//        long B = b.nextLong();
//        long k = b.nextLong();
//
//        Game game = new Game (a,B,k);
//        game.gameWinner();

// -------------------------------------------------------------
//        // task C
//
//        Scanner C = new Scanner(System.in);
//
//        char c = C.next().charAt(0);
//
//        if (c == 'z') {
//
//            System.out.println('a');
//        }
//
//        else
//        {
//            System.out.println((char) (c+1));
//        }
// -----------------------------------------------------------------

        // Task D

//        Scanner D = new Scanner(System.in);
//
//        long a = D.nextLong();
//        long b = D.nextLong();
//        long c = D.nextLong();
//        long d = D.nextLong();
//
//        if ((a + b - c == d) ||
//                (a + b * c == d) ||
//                (a - b + c == d) ||
//                (a - b * c == d) ||
//                (a * b + c == d) ||
//                (a * b - c == d)) {
//            System.out.println("YES");
//        } else {
//            System.out.println("NO");
//        }
// ------------------------------------------------------------------
        // Task E

//        Scanner E = new Scanner(System.in);
//
//        int a = E.nextInt();
//        int b = E.nextInt();
//
//        if (a > 0 && b > 0 && Math.abs(a - b) <= 1) {
//            System.out.println("YES");
//        } else {
//            System.out.println("NO");
//        }
// --- -------------------------------------------------------------------

//   Task F


//        Scanner F = new Scanner(System.in);
//
//        long a = F.nextLong();
//        long b = F.nextLong();
//
//        // Bitwise addition without carry is equivalent to the XOR operation
//        long result = a ^ b;
//
//        System.out.println(result);


//  ----------------------------------------------------------------------------------

        // Task G

//        Scanner G = new Scanner(System.in);
//
//        long n = G.nextLong(); // eyes
//        long m = G.nextLong(); // mouths
//        long k = G.nextLong(); // bodies
//
//        long type2 = Math.min(n, Math.min(m, k));
//
//        n -= type2;
//        m -= type2;
//        k -= type2;
//
//        long type1 = Math.min(n / 2, k);
//
//        long total = type2 + type1;
//
//        System.out.println(total);


// ---------------------------------------------------------------------------------------------


//        Scanner H = new Scanner(System.in);
//
//        long n = H.nextLong();
//        long k = H.nextLong();
//        long a = H.nextLong();
//
//        double result = (double) n * k / a;
//        long intResult = (long) ((double) n * k / a);
//
//        if (result != intResult) {
//            System.out.println("double");
//        } else if (intResult >= -2147483648L && intResult <= 2147483647L) {
//            System.out.println("int");
//        } else {
//            System.out.println("long long");
//        }


// ------------------------------------------------------------------------------------

        // task I
        Scanner I = new Scanner(System.in);
        int number = I.nextInt();

        int a = number % 10;
        int b = number / 10;

        // Check if 'a' is not 0 to avoid division by zero crash,
        // and check the divisibility condition both ways
        if (a != 0 && b % a == 0 || b != 0 && a % b == 0) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }



    }

}






