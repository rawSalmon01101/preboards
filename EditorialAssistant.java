import java.util.Scanner;

public class EditorialAssistant
{
    private String sentence;

    public EditorialAssistant()
    {
        sentence = "";
    }

    public void input()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("INPUT: ");
        String str = sc.nextLine().trim();

        if (str.length() == 0)
        {
            System.out.println("Invalid Input");
            System.exit(1);
        }

        // Check if input terminates with '.' or '?'
        char lastChar = str.charAt(str.length() - 1);
        if (lastChar != '.' && lastChar != '?')
        {
            System.out.println("Invalid Input");
            System.exit(1);
        }

        // Remove the terminal punctuation for easier word processing
        sentence = str.substring(0, str.length() - 1).trim();
    }

    private String toTitleCase(String word)
    {
        if (word.length() == 0)
            return word;
        
        String first = word.substring(0, 1).toUpperCase();
        String rest = word.substring(1).toLowerCase();
        return first + rest;
    }

    public void processAndDisplay()
    {
        String words[] = sentence.split("\\s+");

        System.out.println("\nOUTPUT:");

        // Task 1: Standardize Title Case
        StringBuilder titleCaseStr = new StringBuilder();
        for (int i = 0; i < words.length; i++)
        {
            titleCaseStr.append(toTitleCase(words[i]));
            if (i < words.length - 1)
            {
                titleCaseStr.append(" ");
            }
        }
        System.out.println(titleCaseStr.toString());
        System.out.println();

        // Task 2: Readability Analysis Table
        System.out.println("Word\t\tVowels\tConsonants");

        String longest = words[0];
        String shortest = words[0];

        for (int i = 0; i < words.length; i++)
        {
            String w = words[i];
            int vowels = 0;
            int consonants = 0;

            String lowerW = w.toLowerCase();
            for (int j = 0; j < lowerW.length(); j++)
            {
                char c = lowerW.charAt(j);
                if (Character.isLetter(c))
                {
                    if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
                    {
                        vowels++;
                    }
                    else
                    {
                        consonants++;
                    }
                }
            }

            // Print table row with aligned tabs
            String displayWord = toTitleCase(w);
            String tabSpacing = displayWord.length() >= 8 ? "\t" : "\t\t";
            System.out.println(displayWord + tabSpacing + vowels + "\t" + consonants);

            // Task 3: Track first longest and shortest word
            if (w.length() > longest.length())
            {
                longest = w;
            }
            if (w.length() < shortest.length())
            {
                shortest = w;
            }
        }

        System.out.println();
        System.out.println("Longest Word: " + toTitleCase(longest));
        System.out.println("Shortest Word: " + toTitleCase(shortest));
    }

    public static void main(String[] args)
    {
        EditorialAssistant assistant = new EditorialAssistant();
        assistant.input();
        assistant.processAndDisplay();
    }
}