import java.util.Scanner;
public class Main {
    private static Scanner teclado = new Scanner(System.in);
    public static void main(String[] args) {
    

        try{
            Estudiante.ValidarEstudiante("Angel",19,3.3);
            System.out.println("Estudiante registrado correctamente.");
        }
        catch(Exception error){
            System.out.println(error.getMessage());
        }
        finally{
            System.out.println("Ya termino patronnnnn");
        }    
    }

    
}
