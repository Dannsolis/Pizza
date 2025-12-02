import java.util.ArrayList;
import java.util.List;

    public class MainPizzeria {

        public static void main(String[] args) {

            List<Pedido> pedidos = new ArrayList<>();

            pedidos.add(new PedidoPizza(
                    "Carlos Perez",
                    "Av. Principal",
                    10.50,
                    TipoComida.PIZZA,
                    true,
                    "Mediana",
                    new String[]{"Queso", "Jamón", "Aceitunas"}
            ));

            pedidos.add(new PedidoHamburguesa(
                    "Ana Torres",
                    "Barrio Central",
                    8.00,
                    TipoComida.HAMBURGUESA,
                    true,
                    true,
                    2
            ));

            for (Pedido p : pedidos) {
                System.out.println("=================================");
                p.mostrarDetallesEspeciales();
                p.mostrarResumenPedido();
                System.out.println("Total: $" + p.calcularCostoTotal());
                System.out.println("Tiempo: " + p.estimarTiempoEntrega() + " min");
            }
        }
    }

