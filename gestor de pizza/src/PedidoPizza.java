public class PedidoPizza {
    private String tamanio;
    private String[] ingredientesExtras;

    public PedidoPizza(String cliente, String direccion, double precioBase, TipoComida tipo, boolean delivery,
                       String tamanio, String[] ingredientesExtras) {
        super(cliente, direccion, precioBase, tipo, delivery);
        this.tamanio = tamanio;
        this.ingredientesExtras = ingredientesExtras;
    }

    @Override
    public double calcularCostoTotal() {
        double total = getPrecioBase();

        if (isDelivery()) {
            total += 3.50;
        }

        return total;
    }

    @Override
    public void mostrarResumenPedido() {
        System.out.println("Cliente: " + getCliente());
        System.out.println("Tipo: " + getTipo());
        System.out.println("Precio Base: $" + getPrecioBase());
        System.out.println("Delivery: " + (isDelivery() ? "Sí" : "No"));
    }

    @Override
    public int estimarTiempoEntrega() {
        int tiempo = 25;

        if (isDelivery()) {
            tiempo += 10;
        }

        return tiempo;
    }

    @Override
    public void mostrarDetallesEspeciales() {
        System.out.println("Tamaño: " + tamanio);
        System.out.print("Ingredientes extra: ");
        for (String i : ingredientesExtras) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
