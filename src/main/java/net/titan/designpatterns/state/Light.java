package net.titan.designpatterns.state;

public class Light {

    private LightState lightState;


    public Light(){
        lightState = new OffState();
        System.out.println("the light is off");
    }


    public void setState(LightState lightState){
        this.lightState = lightState;
    }

    public LightState getState(){
        return this.lightState;
    }

    public void change(){
        this.lightState.toggle(this);
    }
}
