import java.util.StringTokenizer;

import simple.ansi;

import java.util.Scanner;

public class Cybersecurity
{
    private final String[] dict = {"ACCOUNT", "VERIFY", "PASSWORD", "LOGIN", "BANK", "URGENT"};
    private String msg;
    private boolean isNotValid;
    private String tokenizedWords[];
    private boolean tagPhishingTokenized[];

    public Cybersecurity()
    {
        msg = "";
        isNotValid = false;
    }

    public void input()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("INPUT= ");
        String msg = sc.nextLine();

        checkTerminals(msg);

        if (!isNotValid)
            this.msg = msg;
        else
        {
            System.out.println("INVALID INPUT");
            System.exit(1);
        }
    }

    private void checkTerminals(String str)
    {
        char last = str.charAt(str.length() -1);

        if (last != '.' && last != '?' && last != '!')
            isNotValid = true;
    }

    private void tokenizeWords()
    {
        StringTokenizer st = new StringTokenizer
        (
            msg.substring(0, msg.length() - 1),
            " "
        );

        tokenizedWords = new String[st.countTokens()];
        int ptr = 0;

        while (st.hasMoreTokens())
            tokenizedWords[ptr++] = st.nextToken();
    }

    private void printTokenizedWords()
    {
        for (int i = 0; i < tokenizedWords.length; i++)
        {
            System.out.print(tokenizedWords[i].toUpperCase() + " ");
        }
    }

    @Deprecated
    private int getPhisingMatches()
    {
        int res = 0; //phishing words found

        for (int i = 0; i < tokenizedWords.length; i++)
            for (int j = 0; j < dict.length; j++)
                if (tokenizedWords[i].trim().equalsIgnoreCase(dict[j]))
                    res++;

        return res;
    }

    private void markPhising()
    {
        tagPhishingTokenized = new boolean[tokenizedWords.length];

        for (int i = 0; i < tokenizedWords.length; i++)
            for (int j = 0; j < dict.length; j++)
                if (tokenizedWords[i].trim().equalsIgnoreCase(dict[j]))
                    tagPhishingTokenized[i] = true;
    }

    private String reverse(String str)
    {
        StringBuffer rev = new StringBuffer(str);
        return rev.reverse().toString();
    }

    private String[] getReversedPhishing()
    {
        String res[] = new String[tokenizedWords.length];

        //make value copy of tokenizedWords
        for (int i = 0; i < tokenizedWords.length; i++)
            res[i] = tokenizedWords[i];

        for (int i = 0; i < tagPhishingTokenized.length; i++)
            if (tagPhishingTokenized[i])
                res[i] = reverse(res[i]);

        return res;
    }

    private String getSafetyAssessment(int count)
    {
        if (count == 0)
            return "SAFE";
        else if (count > 0 && count <= 2)
            return "SUSPICIOUS";
        else if (count > 2)
            return "PHISHING";

        return "";
    }

    private void display()
    {
        tokenizeWords();
        markPhising();

        System.out.println("In Upppercase: ");
        printTokenizedWords();

        System.out.println("\nTotal number of words: " + tokenizedWords.length);
        System.out.println("Total phishing keywords: " + getPhisingMatches());

        System.out.println("Risk assessment: " + getSafetyAssessment(getPhisingMatches()));

        System.out.println("Encrypted: ");
        String encrypted[] = getReversedPhishing();

        for (int i = 0; i < encrypted.length; i++)
            System.out.print(encrypted[i] + ' ');
    }

    public static void main(String[] args) 
    {
        Cybersecurity c = new Cybersecurity();
        c.input();
        c.display();
    }
}