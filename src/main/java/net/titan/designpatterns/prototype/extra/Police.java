package net.titan.designpatterns.prototype.extra;

public class Police {

    private int taille;

    public Police(int taille) {
        this.taille = taille;
    }

    public int getTaille() {
        return taille;
    }

    @Override
    public String toString() {
        return "Police{" +
                "taille=" + taille +
                '}';
    }

    public void setTaille(int taille) {
        this.taille = taille;
    }
}
