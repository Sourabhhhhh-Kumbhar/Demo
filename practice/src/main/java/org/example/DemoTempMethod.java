package org.example;

public class DemoTempMethod
{
    public static void main(String[] args)
    {
        int a = 10;
        int b = 20;

        int temp;       //Temporary Variable

        temp = a;
        a = b;
        b = temp;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
