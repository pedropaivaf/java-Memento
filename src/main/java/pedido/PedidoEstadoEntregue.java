package pedido;

public class PedidoEstadoEntregue implements PedidoEstado {
    private static final PedidoEstadoEntregue instance = new PedidoEstadoEntregue();
    private PedidoEstadoEntregue() {}
    public static PedidoEstadoEntregue getInstance() { return instance; }
    public String getNomeEstado() { return "Entregue"; }
}
