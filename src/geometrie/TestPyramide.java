package geometrie;

public class TestPyramide {
    public static void main(String[] args) {
        Prisme p1 = new Prisme();
        Prisme p2 = new Prisme(2,4, 2);

        PyramideBaseCarree py1 = new PyramideBaseCarree();
        PyramideBaseCarree py2 = new PyramideBaseCarree(9, 6);

        Cube c1 = new Cube(35);

        p1.setLongueur(25);
        System.out.println(p1.surface());
        System.out.println(py2.volume());
        py1.setHauteur(35);
        System.out.println(py1.volume());
        System.out.println(py2.surface());
        System.out.println(c1.surface());


    }
}
