public class App {
    public static void main(String[] args) throws Exception {
        
        Estudiante estudiante1 = new Estudiante("Juan", "Perez", 20, "Ingeniería en Sistemas", 8.5);
        Estudiante estudiante2 = new Estudiante("Maria", "Gomez", 22, "Medicina", 9.0);
        Estudiante estudiante3 = new Estudiante("Carlos", "Lopez", 19, "Derecho", 7.5);
    
        Estudiante estudiantes[] = {estudiante1, estudiante2, estudiante3};
    
        for(int i = 0; i < estudiantes.length; i++) {
            System.out.println("Estudiante " + (i+1) + ":");
            System.out.println("Nombre: " + estudiantes[i].getNombre());
            System.out.println("Apellido: " + estudiantes[i].getApellido());
            System.out.println("Carrera: " + estudiantes[i].getCarrera());
            System.out.println("Edad: " + estudiantes[i].getEdad());
            System.out.println("Promedio: " + estudiantes[i].getPromedio());
        }
    }   
}
