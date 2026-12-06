import java.util.Scanner;

public class PremiumID
{
    private long ID; // input ID 
    
    public PremiumID()
    {
        ID = 0L;
    }
    
    public void setID()
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("N = ");
        long ID = 0L;
        
        while (ID <= 0)
        {
            ID = sc.nextLong();
        }
        
        this.ID = ID;
    }
    
    private boolean isPrime(long n)
    {
        if (n <= 1)
            return false;
            
        for (long i = 2; i * i <= n; i++)
        {
            if (n % i == 0)
                return false;
        }
                
        return true;
    }
    
    private boolean isCircularPrime(long n)
    {
        long rot = n; 
        boolean isCircular = true;
        
        // Find the length (number of digits) of the number
        long dup = n;
        long length = 0;
        while (dup != 0)
        {
            length++;
            dup /= 10;
        }
        
        long divisor = (long) Math.pow(10, length - 1);
        
        // Check each cyclic shift for primality
        do
        {
            System.out.print(rot + " ");
            
            if (isPrime(rot)) 
            {
                long fDigit = rot / divisor;
                long trail = rot % divisor;
                
                rot = trail * 10 + fDigit;
            }
            else
            {
                isCircular = false;
                break; // Exit early if any shift is not prime
            }
        }
        while (rot != n);
        
        System.out.println();
        return isCircular;
    }
    
    public void display()
    {
        if (isCircularPrime(ID))
            System.out.println(ID + " is a valid user ID (Circular Prime)");
        else
            System.out.println(ID + " is NOT a valid user ID");
    }
    
    public static void main(String args[])
    {
        PremiumID pid = new PremiumID();
        pid.setID();
        pid.display();
    }
}