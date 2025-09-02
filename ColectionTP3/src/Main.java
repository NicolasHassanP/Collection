import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        Map<String, Curso> cursos = new HashMap<>();

        cursos.put("CS101", Curso.builder().nombre("ProgramacionIII").docente("Cortez").build());
        cursos.put("CS102", Curso.builder().nombre("Base de Datos").docente("Yacomo").build());
        cursos.put("CS103", Curso.builder().nombre("Ingles").docente("Buccella").build());

        Curso cursoRecuperado = cursos.get("CS102");
        System.out.println("Curso recuperado: " + cursoRecuperado);

        System.out.println("\nRecorriendo el HashMap con entrySet: ");
        for (Map.Entry<String, Curso> entry : cursos.entrySet()) {
            System.out.println("Código: " + entry.getKey() + " -----> " + entry.getValue());
        }
    }
}