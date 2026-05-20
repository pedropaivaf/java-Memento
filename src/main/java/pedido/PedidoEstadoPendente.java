package pedido;

public class PedidoEstadoPendente implements PedidoEstado {
    private static final PedidoEstadoPendente instance = new PedidoEstadoPendente();
    private PedidoEstadoPendente() {}
    public static PedidoEstadoPendente getInstance() { return instance; }
    public String getNomeEstado() { return "Pendente"; }
}
