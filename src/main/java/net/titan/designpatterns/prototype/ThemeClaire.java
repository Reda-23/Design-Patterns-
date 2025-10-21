package net.titan.designpatterns.prototype;

import net.titan.designpatterns.prototype.extra.Couleur;
import net.titan.designpatterns.prototype.extra.Police;

import java.util.ArrayList;
import java.util.List;

public class ThemeClaire implements Theme{

    private List<Couleur> couleur;
    private List<Police> police;


    public ThemeClaire(List<Couleur> couleur, List<Police> police) {
        this.couleur = couleur;
        this.police = police;
    }

    public List<Couleur> getCouleur() {
        return couleur;
    }

    public void setCouleur(List<Couleur> couleur) {
        this.couleur = couleur;
    }

    public List<Police> getPolice() {
        return police;
    }

    public void setPolice(List<Police> police) {
        this.police = police;
    }

    @Override
    public String toString() {
        return "ThemeClaire{" +
                "couleur=" + couleur +
                ", police=" + police +
                '}';
    }

    @Override
    public ThemeClaire cloneProfonde() {
        List<Couleur> cloneCouleur = couleur.stream()
                .map(c -> new Couleur(c.getHex()))
                .toList();

        List<Police> clonePolice = police.stream()
                .map(p -> new Police(p.getTaille()))
                .toList();

        return new ThemeClaire(cloneCouleur,clonePolice);
    }
}
