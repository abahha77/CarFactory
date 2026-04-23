package org.example;

public class Car {

    private int speed;
    private Engine engType;

    public Car(Engine eng)
    {
        this.engType=eng;

    }

    public void setEngine(Engine eng)
    {
        this.engType=eng;
        System.out.println("The selected Engine is" + " "+engType.getClass().getName().substring(12));
    }
    public void Start(){
        speed=0;
        System.out.println("car Started Moving At Speed"+" "+ speed);
    }

    public void Stop(){
        if(speed!=0)
        {
            speed=0;
            System.out.println("car Stopped");
        }
        else
        {
            System.out.println("Car Not Moving");
        }

    }

    public  void Accelerate(){
        if(speed<200)
        {
            speed+=20;
            System.out.println("Car Moving With A Speed"+" "+ speed);
        }
        else
        {
            System.out.println("Can't Increase At Max Speed "+" "+ speed);
        }

    }

    public void Brake(){
        if(speed>0)
        {
            speed-=20;
            System.out.println("Car Speed Decreased to"+" "+ speed);
        }
        else
        {
            System.out.println("The Car Is Not Moving");
        }

    }
}
