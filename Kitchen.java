import java.util.Scanner;

public class Kitchen
{
    int data[][];

    Kitchen(int row, int col)
    {
        data = new int[row][col];
    }

    public void input()
    {
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Enter data: ");

        for (int i = 0; i < data.length; i++)
        {
            System.out.println("Enter day details: ");

            for (int j = 0; j < data[i].length; j++)    
                data[i][j] = sc.nextInt();
        }
    }

    public int getHighestZoneIndex()
    {
        int idx = 0;
        int sum = 0;

        for (int i = 0; i < data.length; i++)
        {
            int tmp = 0;

            for (int j = 0; j < data[i].length; j++)
                tmp += data[i][j];

            if (tmp > sum)
            {
                sum = tmp;
                idx = i;
            }
        }

        return idx;
    }

    public int[] getAverageOrders()
    {
        int res[] = new int[data.length];

        for (int i = 0; i < data.length; i++)
        {
            int netOrder = 0;

            for (int j = 0; j < data[i].length; j++)
                netOrder += data[i][j];

            res[i] = netOrder / data[i].length;
        }

        return res;
    }

    private void printHigherThanAverage(int avg[])
    {
        for (int i = 0; i < data.length; i++)
        {
            for (int j = 0; j < data[i].length; j++)
            {
                if (data[i][j] > avg[i])
                    System.out.println(j + "  ");
            }
        }
    }

    public void printOrderIncreases()
    {
        for (int i = 0; i < data.length; i++)
        {
            for (int j = 1; j < data[i].length; j++)
            {
                if (data[i][j] > data[i][j - 1])
                {
                    System.out.println("Zone " + i + ", Day " + j + " (Orders increased from " + data[i][j - 1] + " to " + data[i][j] + ")");
                }
            }
        }
    }

    public void display()
    {
        System.out.println("Zone with highest orders: " + getHighestZoneIndex());
        
        System.out.println("Average order for each zone: ");
        int avg[] = getAverageOrders();

        for (int i = 0; i < avg.length; i++)
            System.out.println("Zone " + i + " : " + avg[i]);

        System.out.println("High demand days: ");
        printHigherThanAverage(avg);

        System.out.println("Increase in orders: ");
        printOrderIncreases();
    }
}