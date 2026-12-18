package org.example;

class FindFactorial
{
    void factorial(int n)
    {
        int factorial = 1;

        for(int i = 1; i <= n; i++)
        {
            factorial = factorial * i;
        }

        System.out.println("Factorial is: " + factorial);
    }
}

public class DemoFindTheFactorial
{
    public static void main(String[] args)
    {
        FindFactorial f = new FindFactorial();

        f.factorial(5);
    }
}