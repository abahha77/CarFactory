package org.example;

public class Hybrid implements Engine{

    private final Gas GasEngine=new Gas();
    private final Electric electricEngine=new Electric();

    @Override
    public void incSpeed(int speed) {
        if(speed<50)
        {
            electricEngine.incSpeed(speed);
            System.out.println("Electric Engine is the selected engine");
        }
        else
        {
            GasEngine.incSpeed(speed);
            System.out.println("Gas Engine is the selected engine");
        }

    }

    @Override
    public void decSpeed(int speed) {

        if(speed<50)
        {
            electricEngine.decSpeed(speed);
        }
        else
        {
            GasEngine.decSpeed(speed);
        }
    }
}
