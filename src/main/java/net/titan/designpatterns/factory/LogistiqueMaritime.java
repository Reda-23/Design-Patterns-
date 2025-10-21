package net.titan.designpatterns.factory;

public class LogistiqueMaritime extends LogistiqueFactory{

    @Override
    public Transport creerTransport() {
        return new Navire();
    }
}
