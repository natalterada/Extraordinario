public class Ventas {

    // Atributos de la clase
    String nombreTienda;
    String[] dias;
    double[] ventas;

    // Constructor
    public Ventas(String nombreTienda, double[] ventas) {
        this.nombreTienda = nombreTienda;

        this.dias = new String[]{
            "Lunes", "Martes", "Miercoles",
            "Jueves", "Viernes", "Sabado", "Domingo"
        };

        this.ventas = ventas;
    }

    // Metodo para mostrar las ventas de cada dia
    public void mostrarVentas() {
        System.out.println("Tienda: " + nombreTienda);
        System.out.println("\nVENTAS DE LA SEMANA");

        for (int i = 0; i < dias.length; i++) {
            System.out.println(dias[i] + ": $" + ventas[i]);
        }
    }

    // Metodo para calcular el total de ventas
    public void calcularTotal() {
        double total = 0;

        for (int i = 0; i < ventas.length; i++) {
            total += ventas[i];
        }

        System.out.println("\nTotal de ventas: $" + total);
    }

    // Metodo para identificar el dia con mayores ventas
    public void diaMayorVenta() {
        int mayor = 0;

        for (int i = 1; i < ventas.length; i++) {
            if (ventas[i] > ventas[mayor]) {
                mayor = i;
            }
        }

        System.out.println("\nDia con mayores ventas:");
        System.out.println(dias[mayor] + ": $" + ventas[mayor]);
    }

    // Metodo recursivo para mostrar ventas mayores a $1,000
    public void ventasMayores(int indice) {

        // Condicion para detener la recursividad
        if (indice >= ventas.length) {
            return;
        }

        // Verificar si las ventas son mayores a 1000
        if (ventas[indice] > 1000) {
            System.out.println(dias[indice] + ": $" + ventas[indice]);
        }

        // Llamada recursiva
        ventasMayores(indice + 1);
    }

    // Metodo principal
    public static void main(String[] args) {

        double[] cantidades = {
            800, 1200, 950, 1500, 1100, 700, 1800
        };

        Ventas tienda = new Ventas("Tienda de Nahomy", cantidades);

        tienda.mostrarVentas();
        tienda.calcularTotal();
        tienda.diaMayorVenta();

        System.out.println("\nDias con ventas mayores a $1,000:");
        tienda.ventasMayores(0);
    }
}

