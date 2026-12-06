import java.util.Scanner;

public class AccountVerifier 
{
    private String n; 

    public AccountVerifier()
    {
        n = "";
    }

    public void input()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("account number: ");
        String in = sc.nextLine().trim();

        if (in.length() != 10)
        {
            System.out.println("INVALID FORMAT");
            System.exit(1);
        }

        n = in;
    }

    public boolean validateChecksum()
    {
        int sum = 0;

        for (int i = n.length() - 1; i >= 0; i--)
        {
            if (i % 2 == 0)
            {
                int numAtIndex = Integer.parseInt(n.charAt(i) + "");

                int tmp = numAtIndex * 2;

                if (tmp > 10)
                    tmp = tmp - 9;

                sum += tmp;
            }
            else
                sum += Integer.parseInt(n.charAt(i) + "");
        }

        return sum % 10 == 0;
    }

    private int getDigitalRoot()
    {
        int sum = 0;

        for (int i = 0; i < n.length(); i++)
        {
            sum += Integer.parseInt(n.charAt(i) + "");
        }

        while (sum >= 10)
        {
            int dup = sum, d;

            sum = 0;

            while (dup != 0)
            {
                d = dup % 10;
                sum += d;
                dup /= 10;
            }
        }

        return sum;
    }

    public void display()
    {
        System.out.println("Account number: " + n);

        System.out.print("Checksum : ");
        if (validateChecksum())
            System.out.println("Valid");
        else
            System.out.println("Not Valid.");


        int root = getDigitalRoot();
        System.out.print("Digital root: " + root);
        if (root % 2 == 0)
            System.out.println(" (Root Even)");
        else
            System.out.println(" (Root not even)");
    }

    public static void main(String[] args) 
    {
        AccountVerifier av = new AccountVerifier();

        av.input();
        av.display();
    }
}
