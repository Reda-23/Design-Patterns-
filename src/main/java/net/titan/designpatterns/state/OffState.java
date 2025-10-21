package net.titan.designpatterns.state;

public class OffState implements LightState{


    @Override
    public void toggle(Light light) {
        System.out.println("the light is off , turning on ...");
        light.setState(new OnState());
        System.out.println("light is on");
    }
}
