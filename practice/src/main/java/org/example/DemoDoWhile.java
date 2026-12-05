package org.example;

public class DemoDoWhile
{
    void display()
    {
        int i = 1;

        do {
            System.out.println(i++);

            i++;
        }
        while (i < 10);
        {
            System.out.println(i++);
        }
    }

    public static void main(String[] args)
    {
        DemoDoWhile d = new DemoDoWhile();

        d.display();
    }
}
