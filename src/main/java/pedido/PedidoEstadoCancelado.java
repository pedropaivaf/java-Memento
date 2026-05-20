package pedido;

public class PedidoEstadoCancelado implements PedidoEstado {
    private static final PedidoEstadoCancelado instance = new PedidoEstadoCancelado();
    private PedidoEstadoCancelado() {}
    public static PedidoEstadoCancelado getInstance() { return instance; }
    public String getNomeEstado() { return "Cancelado"; }
}
