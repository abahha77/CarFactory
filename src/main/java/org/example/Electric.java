package org.example;

public class Electric implements Engine{

    private int engSpeed=0;
    @Override
    public void incSpeed(int speed) {
        engSpeed++;
        System.out.println("The Engine Speed is "+" "+engSpeed+" "+"And Car speed is " +" "+speed);
    }

    @Override
    public void decSpeed(int speed) {
        if(engSpeed>0)
        {
            engSpeed--;
            System.out.println("The Engine Speed is "+" "+engSpeed+" "+"And Car speed is " +" "+speed);
        }
        else
        {
            System.out.println("The Engine speed is Zero speed");
        }
    }
}
