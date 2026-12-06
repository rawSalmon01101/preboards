import java.util.Scanner;

/**
 * ReversiblePrime is a class to check whether a non-negative four-digit
 * "Password" is Secure or not. The password is valid as long as it is
 * a "Reversible Prime".
 * Reversible Prime / emirp - A number that remains prime after reversing.
 */
public class ReversiblePrime
{
    //Data members
    int N; //number to check

    /**
     * Default constructor for the class ReversiblePrime
     */
    public ReversiblePrime()
    {
        N = 0;
    }

    /**
     * Setter method to input the data with safety measures
     */
    public void setN()
    {
        Scanner sc = new Scanner (System.in);

        System.out.print("N = ");
        N = sc.nextInt();

        // Validate that N is a 4-digit positive integer (1000 to 9999)
        if (N < 1000 || N > 9999)
        {
            System.out.println("INVALID DATA");
            System.exit(1);
        }
    }

    private boolean isPrime(int n)
    {
        int f = 0;
        for (int i = 1; i <= n; i++)
            if (n % i == 0) 
                f++;

        return f == 2;
    }

    private int reverse(int n)
    {
        int rev = 0;
        while (n != 0)
        {
            int d = n % 10;
            rev = rev * 10 + d;
            n /= 10;
        }
        return rev;
    }

    public void display()
    {
        System.out.println("Original Number: " + N);
        
        int revN = reverse(N);
        System.out.println("Reversed Form: " + revN);

        boolean isOriginalPrime = isPrime(N);
        boolean isReversedPrime = isPrime(revN);

        if (isOriginalPrime && isReversedPrime)
        {
            System.out.println("Status: Reversible Prime (Valid Passcode)");
        }
        else
        {
            System.out.println("Status: NOT a Reversible Prime (Invalid Passcode)");
        }
    }

    public static void main(String[] args)
    {
        ReversiblePrime rp = new ReversiblePrime();
        rp.setN();
        rp.display();
    }
}