package geometrie;

public class Prisme {
    private double longueur;
    private double profondeur;
    private double hauteur;

    public Prisme(){
        longueur = 1;
        profondeur = 1;
        hauteur = 1;
    }
    public Prisme(double longueur, double profondeur, double hauteur){
        this.longueur = longueur;
        this.profondeur = profondeur;
        this.hauteur = hauteur;
    }

    public double getLongueur() {
        return longueur;
    }

    public void setLongueur(double longueur) {
        this.longueur = longueur;
    }

    public double getHauteur() {
        return hauteur;
    }

    public void setHauteur(double hauteur) {
        this.hauteur = hauteur;
    }

    public double getProfondeur() {
        return profondeur;
    }

    public void setProfondeur(double profondeur) {
        this.profondeur = profondeur;
    }

    public double surface(){
        return (longueur * hauteur * 2) + (longueur * profondeur * 2) + (profondeur * hauteur * 2);
    }

    public double volume(){
        return longueur * hauteur * profondeur;
    }
}
