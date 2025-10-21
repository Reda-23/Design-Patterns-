package net.titan.designpatterns.factory;

public class LogistiqueAerienne extends LogistiqueFactory{

    @Override
    public Transport creerTransport() {
        return new Avion();
    }
}
