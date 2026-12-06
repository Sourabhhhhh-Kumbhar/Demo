package org.example;

public class DemoJaggedArray
{
    void display()
    {
        int[][] numbers = {
                {1, 2, 3},
                {4, 5},
                {6, 7, 8, 9},
        };

        System.out.println("Jagged Array Elements: ");

        for(int i = 0; i < numbers.length; i++)
        {
            for(int j = 0; j < numbers[i].length; j++)
            {
                System.out.println(numbers[i][j] + " ");
            }

        }
    }

    public static void main(String[] args)
    {
        DemoJaggedArray obj = new DemoJaggedArray();
        obj.display();
    }
}
