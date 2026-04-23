package org.example;

public class Main {
    public static void main(String[] args) {


        Car gasCar=carFactory.createCar(carFactory.EngineType.Gas);
        gasCar.Start();
        gasCar.Accelerate();
        gasCar.Accelerate();
        gasCar.Accelerate();
        gasCar.Brake();
        gasCar.Stop();
        gasCar.setEngine(new Electric());
        gasCar.Start();
        gasCar.Accelerate();
        gasCar.Brake();
        gasCar.Stop();


        Car electricCar= carFactory.createCar(carFactory.EngineType.Elictric);

        electricCar.Start();
        electricCar.Accelerate();
        electricCar.Brake();
        electricCar.Accelerate();
        electricCar.Accelerate();
        electricCar.Accelerate();
        electricCar.Accelerate();
        electricCar.Accelerate();
        electricCar.Accelerate();
        electricCar.Accelerate();
        electricCar.Accelerate();
        electricCar.Accelerate();
        electricCar.Accelerate();
        electricCar.Accelerate();
        electricCar.setEngine(new Gas());
        electricCar.Start();
        electricCar.Accelerate();
        electricCar.Brake();
        electricCar.Stop();

        Car hybridCar=carFactory.createCar(carFactory.EngineType.Hybrid);

        hybridCar.Start();
        hybridCar.Accelerate();
        hybridCar.Brake();
        hybridCar.Stop();
        hybridCar.Start();
        hybridCar.Accelerate();
        hybridCar.Accelerate();
        hybridCar.Accelerate();
        hybridCar.Brake();
        hybridCar.Stop();
        hybridCar.setEngine(new Gas());
        hybridCar.Start();
        hybridCar.Accelerate();
        hybridCar.Accelerate();
        hybridCar.Brake();
        hybridCar.Stop();

    }
}