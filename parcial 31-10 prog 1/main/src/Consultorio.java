public class Consultorio {
    private String nombre;
    private int cantidad;
    private Persona[] registros;

    public Consultorio(String nombre, int tamanio) {
        this.nombre = nombre;
        registros = new Persona[tamanio];
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Persona[] getRegistros() {
        return registros;
    }

    public void setRegistros(Persona[] registros) {
        this.registros = registros;
    }

    public void agregarPersona(Persona p) {
        if (cantidad < registros.length) { 
            registros[cantidad] = p;
            cantidad++;
        } else {
            System.out.println("No hay espacio disponible en el consultorio");
        }
    }


    public void mostrarRegistros() {
        for (int i = 0; i < cantidad; i++) {
            System.out.println(registros[i].mostrarDatos());
        }
    }


    public void ordenarPorAnioDesc() {
        for (int i = 0; i < cantidad - 1; i++) {
            for (int j = 0; j < cantidad - i - 1; j++) {
              if (registros[j].getAnioRegistro() < registros[j + 1].getAnioRegistro()) { // 🪳 Comparación invertida
                    Persona aux = registros[j+ 1];
                    registros[j + 1] = registros[j];
                    registros[j] = aux;
                }
            }
        }
    }


    public void buscarPorNombre(String nombre) {
        for (int i = 0; i < cantidad; i++) {
            if (registros[i].getNombre().equalsIgnoreCase(nombre)) {
                registros[i].mostrarDatos();
            }
        }


        System.out.println("No se encontro a la persona deseada.");
        
    }


    
}
