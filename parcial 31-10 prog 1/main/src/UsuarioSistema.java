public class UsuarioSistema implements IGestionConsultas {
    private String nombreUsuario;
    private int maxConsultas;
    private Persona[] consultas;

    public UsuarioSistema(String nombreUsuario, int maxConsultas, Persona[] consultas) {
        
        this.nombreUsuario = nombreUsuario;
        this.maxConsultas = maxConsultas;
        this.consultas = consultas;
    }

    @Override
    public void registrarConsultas(Persona p) {
       
    }

    @Override
   public void mostrarConsultas() {
    System.out.println("Consultas registradas por " + nombreUsuario + ":");
    for (int i = 0; i < maxConsultas; i++) {
        Persona p = consultas[i];
        if (p != null) {
            String tipo = p.tipoConsulta();
            System.out.println(p.mostrarDatos() + " → " + tipo);
        }
    }
}


    
}
