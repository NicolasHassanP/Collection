import lombok.Builder;
import lombok.Data;

import java.util.Objects;

@Builder
@Data
public class Producto {

    private String codigo;
    private String descripcion;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Producto producto = (Producto) o;
        return Objects.equals(codigo, producto.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        return "\nProducto [" + "codigo= " + codigo + ", descripcion= " + descripcion + "]";
    }
}
