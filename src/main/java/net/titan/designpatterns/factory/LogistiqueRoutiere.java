package net.titan.designpatterns.factory;

public class LogistiqueRoutiere extends LogistiqueFactory {

    @Override
    public Transport creerTransport() {
        return new Camion();
    }
}
