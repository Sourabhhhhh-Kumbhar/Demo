package org.example;

class Small
{
    void small()
    {
        int a = 30;
        int b = 53;
        int c = 23;

        int smallest = Math.min(a, Math.min(b,c));

        System.out.println("Smallest number is: " + smallest);
        
    }
}

public class DemoFindTheSmallest
{
    public static void main(String[] args)
    {
        Small obj = new Small();
        obj.small();
    }
}
