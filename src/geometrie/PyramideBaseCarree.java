package geometrie;

public class PyramideBaseCarree extends Prisme{
    public PyramideBaseCarree(){
        super();
    }
    public PyramideBaseCarree(double longueur, double hauteur){
        super(longueur,longueur, hauteur);
    }

    @Override
    public double surface(){
        double a = Math.sqrt(Math.pow(getLongueur()/2,2) + Math.pow(getHauteur(),2));
        return Math.pow(getLongueur(),2) + 4 * (getLongueur() * a / 2);
    }
    @Override
    public double volume(){
        return  ((double) 1 / 3) * Math.pow(getLongueur(),2) * getHauteur();
    }


}
