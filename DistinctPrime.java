import java.util.Scanner;

public class DistinctPrime
{
    int primeDigitDict[] = {2, 3, 5, 7};
    int l, h;

    DistinctPrime()
    {
        l = h = 0;
    }

    public void input()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter lower bound (l): ");
        l = sc.nextInt();

        System.out.print("Enter upper bound (h): ");
        h = sc.nextInt();

        // Validation: must be non-negative and l must be less than h
        if (l < 0 || h < 0 || l >= h)
        {
            System.out.println("INVALID DATA");
            System.exit(1);
        }
    }

    public void display()
    {
        System.out.println("All Distinct Primes are: ");

        for (int i = l; i < h; i++)
        {
            if (isDistinctPrime(i))
                System.out.print(i + "  ");
        }
    }

    public boolean isDistinctPrime(int n)
    {
        boolean seen[] = new boolean[10];

        int dup = n, d;

        while (dup != 0)
        {
            d = dup % 10;

            boolean isPrimeDigit = false;
            for (int i = 0; i < primeDigitDict.length; i++)
            {
                if (primeDigitDict[i] == d)
                {
                    isPrimeDigit = true;
                    break;
                }
            }

            if (isPrimeDigit == false)
                return false;
            
            if (seen[d])
                return false;
            else
                seen[d] = true;
        }

        return false;
    }
}