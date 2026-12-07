package org.example;

public class DemoStaticNonStaticMethod
{
    static void staticMethod()
    {
        System.out.println("This is a Static Method");
    }

    void nonStaticMethod()
    {
        System.out.println("This is a Non-Static Method");
    }

    public static void main(String[] args)
    {
        DemoStaticNonStaticMethod.staticMethod();       //Calling Static Method

        DemoStaticNonStaticMethod obj = new DemoStaticNonStaticMethod();
        obj.nonStaticMethod();
    }
}
