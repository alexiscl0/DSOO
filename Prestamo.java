
import java.time.LocalDate;

public class Prestamo {
    private final Material material;
    private final LocalDate fechaPrestamo;
    private LocalDate fechaLimite;

    public Prestamo(Material material) {
        this.material = material;
        this.fechaPrestamo = LocalDate.now();
        this.fechaLimite = fechaPrestamo.plusWeeks(3);
    }

    public String getLibro() { 
        return material.toString(); 
    }

    public LocalDate getFechaPrestamo() { 
        return fechaPrestamo; 
    }

    public LocalDate getFechaDevolucion() { 
        return fechaLimite; 
    }
    
    public boolean estaDevuelto(){
        return material.getDisponible();
    }

    public void devolverForzado() {
        LocalDate fecha=LocalDate.now();
        if(this.fechaLimite == fecha)
            libro.setDisponible(true);
    }
}
