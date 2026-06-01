
// PrimeNumbers.java
public class PrimeNumbers {

   
    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("First 50 Prime Numbers:");
        System.out.println("------------------------");

        int count = 0;
        int num = 2;

        while (count < 50) {
            if (isPrime(num)) {
                System.out.print(num + " ");
                count++;
                if (count % 10 == 0) {
                    System.out.println();
                }
            }
            num++;
        }

        System.out.println("\n------------------------");
        System.out.println("Total: 50 prime numbers printed.");
    }
}
