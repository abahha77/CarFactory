package org.example;

public class carFactory {

    public enum EngineType { Gas, Elictric, Hybrid }

    public static Car createCar(EngineType type) {

        if(type==EngineType.Gas)
            return new Car(new Gas());

        else if(type==EngineType.Elictric)
            return new Car(new Electric());

        else if(type==EngineType.Hybrid)
            return new Car(new Hybrid());

        else
            throw new IllegalArgumentException("Please choose a valid engine type");

    }

}
