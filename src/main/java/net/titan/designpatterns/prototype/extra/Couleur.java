package net.titan.designpatterns.prototype.extra;

public class Couleur {

    private String hex;


    public Couleur(String hex) {
        this.hex = hex;
    }

    public String getHex() {
        return hex;
    }

    @Override
    public String toString() {
        return "Couleur{" +
                "hex='" + hex + '\'' +
                '}';
    }

    public void setHex(String hex) {
        this.hex = hex;
    }
}
