import java.util.*;

public class Material {
    private String Titulo;
    private String Autor;
    private String tipoPublicacion;
    private int ISBM;
    private boolean disponible;
    private int copias;
    private Scanner sc=new Scanner(System.in);

    public Material() {
        setTipoArticulo();
        setTitulo();
        setAutor();
        setCopias();
        setDisponible(true);
    }

    public void setTitulo() {
        System.out.println("Ingrese titulo del libro: ");
        this.Titulo = sc.nextLine();
        sc.nextLine();
    }

    public void setTipoArticulo(){
        System.out.println("Es libro o revists?");
        while (true) {
            String tipo=sc.next().toUpperCase();
            if(tipo.equals("LIBRO")){
                this.tipoPublicacion="Libro";
                break;
            }
            else if(tipo.equals("REVISTA")){
                this.tipoPublicacion="Revista";
                break;
            }
            else
                System.out.println("Dato invalido");
        }
    }

    

    public void setAutor() {
        System.out.println("Ingresar autor del libro: ");
        this.Autor = sc.nextLine();
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void setISBM() {
        int valor;
        do {
           System.out.print("Ingrese un ISBM (mayor a 999): ");
           valor = sc.nextInt();
        } while (valor <= 999);
        this.ISBM = valor;
    }

    public void setCopias(){
        if(this.tipoPublicacion.equals("Libro")){
            System.out.println("Ingrese numero de copias");
            this.copias=sc.nextInt();
        }
        else
            this.copias=1;
    }
    
    public String getTipo(){
        return this.tipoPublicacion;
    }

    public String getTitulo() {
        return this.Titulo;
    }

    public String getAutor() {
        return this.Autor;
    }

    public boolean getDisponible() {
        return this.disponible;
    }

    @Override
    public String toString() {
        return    "  " + getTipo() + "\n"
                + "   - Titulo\t" + getTitulo() + "\n"
                + "   - Autor\t" + getAutor() + "\n"
                + "   - Disponible\t" + getDisponible();
    }
}
