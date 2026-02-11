/**
 *
 * @author Jose
 */
public class AppPunto {
    public static void main(String[] args) {
        Punto a = new Punto("A", 5, 6);
        Punto b = new Punto("B", 20, 20);
        double distancia;
        
        distancia = Math.sqrt(Math.pow((a.getX() - b.getX()), 2) - Math.pow((a.getY() - b.getY()), 2));
        
        System.out.println("La distancia es " + distancia);
    }
}
