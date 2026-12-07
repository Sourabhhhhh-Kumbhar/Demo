package org.example;

class Device
{
    public void powerOn()
    {
        System.out.println("Device is powered on");
    }
}

class Laptop extends Device
{
    public void boot()
    {
        System.out.println("Laptop is Booting...");
    }
}

class GamingLaptop extends Laptop
{
    public void playGames()
    {
        System.out.println("Gaming Laptop is running games");
    }
}

public class DemoMultilevelInheritance
{
    public static void main(String[] args)
    {
        GamingLaptop obj = new GamingLaptop();

        obj.powerOn();
        obj.boot();
        obj.playGames();
    }
}
