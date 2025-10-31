public class App {
    

    public static void main(String[] args) throws Exception {
        Consultorio consu1 = new Consultorio("MiConsultorio", 15);

        Persona pac1 = new Paciente("Tomas", 2024, "Osecac");
        Persona pac2 = new Paciente("Lucas", 2025, "Osecac");
        Persona doc1 = new Profesional("Marcos", 2022, "General");
        Persona doc2 = new Profesional("Andres", 2020,"Traumatologo");

        consu1.agregarPersona(pac1);
        consu1.agregarPersona(pac2);
        consu1.agregarPersona(doc1);
        consu1.agregarPersona(doc2);
        System.out.println("Registros de personas");
        consu1.mostrarRegistros();
        System.out.println("Personas ordenadas por año (Decendente): " );
        consu1.ordenarPorAnioDesc();
        consu1.mostrarRegistros();
        System.out.println("Buscar persona: ");
        consu1.buscarPorNombre("Tomas");

    
    }
}
