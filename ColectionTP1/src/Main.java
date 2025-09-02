import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Alumno> alumnos = new ArrayList<>();
        alumnos.add(Alumno.builder()
                .nombre("Nicolas")
                .nota(9)
                .build());
        alumnos.add(Alumno.builder()
                .nombre("Leandro")
                .nota(10)
                .build());
        alumnos.add(Alumno.builder()
                .nombre("Axel")
                .nota(7)
                .build());

        for (Alumno alumno : alumnos){
            System.out.println(alumno);
        }
    }
}