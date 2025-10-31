public class Profesional extends Persona{
    private String especialidad;

    public Profesional(String nombre, int anioRegistro, String especialidad) {
        super(nombre, anioRegistro);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String mostrarDatos(){
        super.mostrarDatos();
        return "Profesional " + getNombre() + " - Especialidad: " + especialidad + " - Año de registro: " + getAnioRegistro();
    }

    public String tipoConsulta(){
        return null;
    }
}
