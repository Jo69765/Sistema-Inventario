import java.util.ArrayList;
import java.util.List;

// 1. INTERFAZ: Define un comportamiento común para productos que pueden tener descuento.
interface Descontable {
    double aplicarDescuento(double porcentaje);
}

// 2. CLASE ABSTRACTA: Base para todos los tipos de productos.
// Aplica HERENCIA al ser extendida por las subclases.
abstract class Producto {
    private String id;
    private String nombre;
    private double precioBase;

    // Constructor de la clase abstracta
    public Producto(String id, String nombre, double precioBase) {
        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    // Getters y Setters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }

    // MÉTODO ABSTRACTO: Cada subclase debe definir cómo calcula su precio final.
    public abstract double calcularPrecioFinal();

    // Método para mostrar detalles del producto
    public void mostrarInformacion() {
        System.out.println("ID: " + id + " | Nombre: " + nombre + " | Precio Base: $" + precioBase);
    }
}

// 3. SUBCLASE 1: Electrónico (Hereda de Producto e implementa Descontable)
class Electronico extends Producto implements Descontable {
    private int garantiaMeses;

    public Electronico(String id, String nombre, double precioBase, int garantiaMeses) {
        super(id, nombre, precioBase); // Llamada al constructor de la clase madre
        this.garantiaMeses = garantiaMeses;
    }

    // Implementación del método abstracto de Producto
    @Override
    public double calcularPrecioFinal() {
        // Los electrónicos incluyen un 16% de IVA sobre el precio base
        return getPrecioBase() * 1.16;
    }

    // Implementación de la interfaz Descontable
    @Override
    public double aplicarDescuento(double porcentaje) {
        double precioConIva = calcularPrecioFinal();
        return precioConIva - (precioConIva * (porcentaje / 100));
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" -> Tipo: Electrónico | Garantía: " + garantiaMeses + " meses | Precio Final con IVA: $" + String.format("%.2f", calcularPrecioFinal()));
    }
}

// 4. SUBCLASE 2: Alimento (Hereda de Producto)
class Alimento extends Producto {
    private String fechaCaducidad;

    public Alimento(String id, String nombre, double precioBase, String fechaCaducidad) {
        super(id, nombre, precioBase);
        this.fechaCaducidad = fechaCaducidad;
    }

    // Implementación del método abstracto de Producto
    @Override
    public double calcularPrecioFinal() {
        // Los alimentos de primera necesidad no llevan IVA extra
        return getPrecioBase();
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" -> Tipo: Alimento | Caducidad: " + fechaCaducidad + " | Precio Final: $" + String.format("%.2f", calcularPrecioFinal()));
    }
}

// 5. SUBCLASE 3: Ropa (Hereda de Producto e implementa Descontable)
class Ropa extends Producto implements Descontable {
    private String talla;

    public Ropa(String id, String nombre, double precioBase, String talla) {
        super(id, nombre, precioBase);
        this.talla = talla;
    }

    // Implementación del método abstracto de Producto
    @Override
    public double calcularPrecioFinal() {
        // La ropa incluye un 8% de impuesto
        return getPrecioBase() * 1.08;
    }

    // Implementación de la interfaz Descontable
    @Override
    public double aplicarDescuento(double porcentaje) {
        double precioFinal = calcularPrecioFinal();
        return precioFinal - (precioFinal * (porcentaje / 100));
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" -> Tipo: Ropa | Talla: " + talla + " | Precio Final con Impuesto: $" + String.format("%.2f", calcularPrecioFinal()));
    }
}

// 6. CLASE PRINCIPAL: Demostración de Polimorfismo
public class SistemaInventario {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE INVENTARIOS ===");
        System.out.println("------------------------------------------");

        // POLIMORFISMO: Creamos una lista genérica del tipo de la clase abstracta 'Producto'
        // pero almacenamos objetos de sus subclases (Electronico, Alimento, Ropa).
        List<Producto> inventario = new ArrayList<>();

        inventario.add(new Electronico("E01", "Laptop HP", 12000.0, 12));
        inventario.add(new Alimento("A01", "Cereal Integral", 65.0, "2026-12-31"));
        inventario.add(new Ropa("R01", "Chamarra de Mezclilla", 850.0, "L"));
        inventario.add(new Electronico("E02", "Audífonos Bluetooth", 1500.0, 6));

        // DEMOSTRACIÓN DE POLIMORFISMO:
        // Recorremos la lista llamando a los mismos métodos 'mostrarInformacion()' y 'calcularPrecioFinal()'.
        // Cada objeto responderá de acuerdo a su propia implementación de la subclase.
        double totalInventario = 0;

        for (Producto prod : inventario) {
            prod.mostrarInformacion();
            totalInventario += prod.calcularPrecioFinal();
            
            // Verificamos polimórficamente si el producto implementa la interfaz Descontable
            if (prod instanceof Descontable) {
                Descontable prodDescontable = (Descontable) prod;
                double precioOferta = prodDescontable.aplicarDescuento(15); // 15% de descuento
                System.out.println("    [OFERTA 15% OFF]: $" + String.format("%.2f", precioOferta));
            }
            System.out.println("------------------------------------------");
        }

        System.out.println("VALOR TOTAL DEL INVENTARIO: $" + String.format("%.2f", totalInventario));
    }
}