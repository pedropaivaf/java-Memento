package pedido;

public class PedidoEstadoEmEntrega implements PedidoEstado {
    private static final PedidoEstadoEmEntrega instance = new PedidoEstadoEmEntrega();
    private PedidoEstadoEmEntrega() {}
    public static PedidoEstadoEmEntrega getInstance() { return instance; }
    public String getNomeEstado() { return "EmEntrega"; }
}
