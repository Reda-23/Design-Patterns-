package net.titan;



import net.titan.designpatterns.state.Light;

public class Main {


    public static void main(String[] args) {


        Light light = new Light();
        System.out.println("--------------------------------------");
        light.change();
        System.out.println("--------------------------------------");
        light.change();





    }
}
