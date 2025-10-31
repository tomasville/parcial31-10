public class Paciente extends Persona{
    private String obraSocial;

    public Paciente(String nombre, int anioRegistro, String obraSocial) {
        super(nombre, anioRegistro);
        this.obraSocial = obraSocial;
    }

    public String getObraSocial() {
        return obraSocial;
    }

    public void setObraSocial(String obraSocial) {
        this.obraSocial = obraSocial;
    }
    
    @Override
    public String mostrarDatos(){
        super.mostrarDatos();
        return "Paciente: " + getNombre() + " - Obra soscial: " + obraSocial + " - Año de registro: " + getAnioRegistro();
    }
}
