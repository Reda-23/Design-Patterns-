package net.titan.designpatterns.factory;

public abstract class LogistiqueFactory {

    public abstract Transport creerTransport();


    public  String livrer(){
        Transport transport = creerTransport();
        return transport.livrer() + " A Débuter |||";
    }



}
