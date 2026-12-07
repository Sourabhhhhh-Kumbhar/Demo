package org.example;

class StringBufferOps
{
    void display()
    {
        StringBuffer sb = new StringBuffer("Hello");

        System.out.println("Original String = " + sb);

        sb.append(" Java");
        System.out.println("Append = " + sb);

        sb.insert(5, "World");
        System.out.println("Insert = " + sb);

        sb.replace(6, 11, "Java");
        System.out.println("Replace = " + sb);

        sb.delete(5, 10);
        System.out.println("Delete = " + sb);

        sb.reverse();
        System.out.println("Reverse = " + sb);

        System.out.println("Length = " + sb.length());
    }
}

public class DemoStringBuffer
{
    public static void main(String[] args)
    {
        StringBufferOps obj = new StringBufferOps();
        obj.display();
    }
}