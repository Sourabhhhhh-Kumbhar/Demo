package org.example;

class Hey
{
    void checkEvenOdd(int a)
    {
        if(a % 2 == 0)
        {
            System.out.println("Even");
        }
        else
        {
            System.out.println("Odd");
        }
    }
}
public class DemoEvenOdd
{
    public static void main(String[] args)
    {
        Hey h = new Hey();

        h.checkEvenOdd(5);
    }
}