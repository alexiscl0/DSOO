import java.time.LocalDate;
import java.util.*;

public class Miembro {
    private String nombre;
    private String tipoMiembro;
    private int maxPrestamos;
    private ArrayList<Prestamo> prestamos=new ArrayList<>();
    private Scanner sc=new Scanner(System.in);
    //Indentificar
    public Miembro(){
        setNombre();
        setTipoMiembro();
    }
    //setnombre
    public void setNombre(){
        this.nombre=sc.next();
    }
    public void setTipoMiembro(){
        this.tipoMiembro=sc.next().toUpperCase();
    }
    //getnombre
    public String getNombre(){
        return nombre;
    }
    public String getTipoMiembro(){
        return tipoMiembro;
    }
    //Limite de Prestamos
    public int limitePrestamos(){
        if(tipoMiembro.equals("STAFF"))
            maxPrestamos=12;
        else{
            maxPrestamos=6;}
        return maxPrestamos;
    }

    public boolean puedeTomar(Material material) {
        if (material == null || !material.getDisponible()) 
            return false;
        if (!puedePrestar()) 
            return false;

        Prestamo p = new Prestamo(material);
        prestamos.add(p);
        material.setDisponible(false);
        return true;
    }

    public int numeroPrestamosActivos() {
        int c = 0;
        for (Prestamo p : prestamos) 
            if (!p.estaDevuelto()) 
                c++;
        return c;
    }

    public boolean puedePrestar() {
        return numeroPrestamosActivos() < limitePrestamos();
    }

    public boolean devolverPorTitulo(String titulo, LocalDate fecha) {
        for (Prestamo p : prestamos) {
            if (!p.estaDevuelto() && p.getLibro().getTitulo().equalsIgnoreCase(titulo)) {
                p.devolver(fecha);
                return true;
            }
        }
        return false;
    }
    
}
