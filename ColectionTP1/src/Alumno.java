import lombok.Builder;
import lombok.Data;


@Builder
@Data
public class Alumno {

    private String nombre;
    private long nota;

    @Override
    public String toString(){
        return "\nAlumno: [nombre= " + nombre + ", nota= " + nota + "]";
    }
}
