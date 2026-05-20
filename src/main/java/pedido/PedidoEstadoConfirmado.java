package pedido;

public class PedidoEstadoConfirmado implements PedidoEstado {
    private static final PedidoEstadoConfirmado instance = new PedidoEstadoConfirmado();
    private PedidoEstadoConfirmado() {}
    public static PedidoEstadoConfirmado getInstance() { return instance; }
    public String getNomeEstado() { return "Confirmado"; }
}
