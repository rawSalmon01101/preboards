import java.util.Scanner;

public class Gamertag
{
    int n; // number of players to analyze
    String tags[];
    int scores[];

    public Gamertag()
    {
        n = 0;
        tags = null;
        scores = null;
    }

    public void input()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of players (5 to 15): ");
        n = Integer.parseInt(sc.nextLine().trim());

        if (n < 5 || n > 15)
        {
            System.out.println("INVALID NUMBER OF PLAYERS");
            System.exit(1);
        }

        tags = new String[n];
        scores = new int[n];

        for (int i = 0; i < n; i++)
        {
            System.out.print("Enter tag for player " + (i + 1) + " (e.g., PRO-007): ");
            tags[i] = sc.nextLine().trim();

            System.out.print("Enter score for player " + (i + 1) + ": ");
            scores[i] = Integer.parseInt(sc.nextLine().trim());
        }
    }

    public boolean isValidTag(String tag)
    {
        int dashIndex = tag.indexOf('-');
        if (dashIndex == -1)
            return false;

        String namePart = tag.substring(0, dashIndex);
        String numPart = tag.substring(dashIndex + 1);

        // Name must exist and consist entirely of uppercase letters
        if (namePart.length() == 0)
            return false;

        for (int i = 0; i < namePart.length(); i++)
        {
            char c = namePart.charAt(i);
            if (!Character.isUpperCase(c))
                return false;
        }

        // Number part must be exactly 3 digits
        if (numPart.length() != 3)
            return false;

        for (int i = 0; i < numPart.length(); i++)
        {
            char c = numPart.charAt(i);
            if (!Character.isDigit(c))
                return false;
        }

        return true;
    }

    public void checkAndDisplayTags()
    {
        System.out.println("\n--- Tag Validation Results ---");
        for (int i = 0; i < n; i++)
        {
            if (isValidTag(tags[i]))
            {
                System.out.println(tags[i] + " : Valid Tag");
            }
            else
            {
                System.out.println(tags[i] + " : Invalid Tag");
            }
        }
    }

    public void findTeams()
    {
        System.out.println("\n--- Team Mates (Exact Pairs) ---");
        boolean foundTeam = false;
        boolean processed[] = new boolean[n];

        for (int i = 0; i < n; i++)
        {
            if (!isValidTag(tags[i]) || processed[i])
                continue;

            String numI = tags[i].substring(tags[i].indexOf('-') + 1);
            int count = 1;
            int combinedScore = scores[i];
            String teamDisplay = tags[i];

            for (int j = i + 1; j < n; j++)
            {
                if (!isValidTag(tags[j]) || processed[j])
                    continue;

                String numJ = tags[j].substring(tags[j].indexOf('-') + 1);
                if (numI.equals(numJ))
                {
                    count++;
                    combinedScore += scores[j];
                    teamDisplay += " and " + tags[j];
                    processed[j] = true;
                }
            }

            // Display teams having exactly two players
            if (count == 2)
            {
                System.out.println("Team Number " + numI + ": " + teamDisplay + " | Combined Score: " + combinedScore);
                foundTeam = true;
            }
            processed[i] = true;
        }

        if (!foundTeam)
        {
            System.out.println("NO COMPLETE TEAMS FOUND");
        }
    }

    public void findTopScorer()
    {
        System.out.println("\n--- Top Scorer ---");
        int maxScore = -1;
        boolean hasValid = false;

        for (int i = 0; i < n; i++)
        {
            if (isValidTag(tags[i]))
            {
                hasValid = true;
                if (scores[i] > maxScore)
                {
                    maxScore = scores[i];
                }
            }
        }

        if (!hasValid)
        {
            System.out.println("NO VALID TAGS FOUND");
            return;
        }

        System.out.println("Highest Score: " + maxScore);
        System.out.println("Achieved by:");
        for (int i = 0; i < n; i++)
        {
            if (isValidTag(tags[i]) && scores[i] == maxScore)
            {
                System.out.println(" - " + tags[i] + " (Score: " + scores[i] + ")");
            }
        }
    }

    public static void main(String[] args)
    {
        Gamertag gt = new Gamertag();

        gt.input();
        gt.checkAndDisplayTags();
        gt.findTeams();
        gt.findTopScorer();
    }
}