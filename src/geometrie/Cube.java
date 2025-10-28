package geometrie;

public class Cube extends Prisme{

    public Cube(){
        super();
    }
    public Cube(double longueur){
        super(longueur,longueur,longueur);
    }

    @Override
    public double surface(){
        return  6 * Math.pow(getLongueur(), 2);
    }
    @Override
    public double volume(){
        return Math.pow(getLongueur(), 3);
    }

    public double getCote(){
        return  getLongueur();
    }

    public void setCote(double cote){
        setHauteur(cote);
        setLongueur(cote);
        setProfondeur(cote);
    }

}
