public class Estudiante {
    
    private String nombre;
    private int edad;
    private double indiceAcademico;

    public static void ValidarEstudiante(String nombre, int edad, double indiceAcademico) throws Exception
    {
        if (nombre == null){
            throw new Exception("Error: El nombre no puede estar vacio");
        }
        if (edad < 18)
        {
             throw new Exception("Error: La edad tiene que ser igual o mayor a 18");
        }
        if (indiceAcademico < 0.0 || indiceAcademico > 4.0)
        {
             throw new Exception("Error: El indice debe de ser en base a 4.0");
        }
    }  

    public String getNombre()
    {
        return nombre;
    }

    public int getEdad()
    {
        return edad;
    }

    public double getIndiceAcademico()
    {
        return indiceAcademico;
    }

    public void setNombre(String nombre )
    {
        this.nombre = nombre;
    }

    public void setEdad(int edad)
    {
        this.edad = edad;
    }

    public void setIndiceAcademico(double indiceAcademico)
    {
        this.indiceAcademico = indiceAcademico;
    }
}
