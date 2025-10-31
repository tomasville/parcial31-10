public class Persona {
    private String nombre;
    private int anioRegistro;
    
    public Persona(String nombre, int anioRegistro) {
        this.nombre = nombre;
        this.anioRegistro = anioRegistro;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAnioRegistro() {
        return anioRegistro;
    }

    public void setAnioRegistro(int anioRegistro) {
        this.anioRegistro = anioRegistro;
    }

    public String mostrarDatos(){
        return "Persona: " + nombre + " - Año de registro: " + anioRegistro;
    }
}
