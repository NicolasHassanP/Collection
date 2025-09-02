import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Set<Producto> productos = new HashSet<>();
        Producto p1 = Producto.builder()
                .codigo("ABC")
                .descripcion("Monitor LG")
                .build();
        Producto p2 = Producto.builder()
                .codigo("ABC")
                .descripcion("Anteojos")
                .build();
        Producto p3 = Producto.builder()
                .codigo("DEF")
                .descripcion("Lapiz de grafito")
                .build();
        Producto p4 = Producto.builder()
                .codigo("GHI")
                .descripcion("Humidificador")
                .build();
        Producto p5 = Producto.builder()
                .codigo("JKL")
                .descripcion("Samsung A05")
                .build();
        Producto p6 = Producto.builder()
                .codigo("DEF")
                .descripcion("Termo Stanley")
                .build();

        productos.add(p1);
        productos.add(p2);
        productos.add(p3);
        productos.add(p4);
        productos.add(p5);
        productos.add(p6);

        productos.forEach(System.out::println);
    }
}