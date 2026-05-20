package pedido;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void deveArmazenarEstados() {
        System.out.println("[MEMENTO] setEstado() -> historico deve crescer");
        Pedido pedido = new Pedido("PED-001");
        pedido.setEstado(PedidoEstadoPendente.getInstance());
        pedido.setEstado(PedidoEstadoConfirmado.getInstance());
        System.out.println("  -> historico: " + pedido.getHistorico().size() + " estados (esperado: 2)");
        assertEquals(2, pedido.getHistorico().size());
    }

    @Test
    void deveRestaurarEstadoInicial() {
        System.out.println("[MEMENTO] restaurarEstado(0) -> volta ao estado Pendente");
        Pedido pedido = new Pedido("PED-002");
        pedido.setEstado(PedidoEstadoPendente.getInstance());
        pedido.setEstado(PedidoEstadoConfirmado.getInstance());
        pedido.restaurarEstado(0);
        System.out.println("  -> estado restaurado: " + pedido.getEstado().getNomeEstado() + " (esperado: Pendente)");
        assertEquals(PedidoEstadoPendente.getInstance(), pedido.getEstado());
    }

    @Test
    void deveRestaurarEstadoIntermediario() {
        System.out.println("[MEMENTO] restaurarEstado(1) -> volta ao Confirmado apos avanco");
        Pedido pedido = new Pedido("PED-003");
        pedido.setEstado(PedidoEstadoPendente.getInstance());
        pedido.setEstado(PedidoEstadoConfirmado.getInstance());
        pedido.setEstado(PedidoEstadoEmEntrega.getInstance());
        pedido.setEstado(PedidoEstadoEntregue.getInstance());
        pedido.restaurarEstado(1);
        System.out.println("  -> estado restaurado: " + pedido.getEstado().getNomeEstado() + " (esperado: Confirmado)");
        assertEquals(PedidoEstadoConfirmado.getInstance(), pedido.getEstado());
    }

    @Test
    void deveRestaurarEstadoCancelado() {
        System.out.println("[MEMENTO] restaurarEstado -> desfaz cancelamento");
        Pedido pedido = new Pedido("PED-004");
        pedido.setEstado(PedidoEstadoPendente.getInstance());
        pedido.setEstado(PedidoEstadoConfirmado.getInstance());
        pedido.setEstado(PedidoEstadoCancelado.getInstance());
        pedido.restaurarEstado(1);
        System.out.println("  -> estado restaurado: " + pedido.getEstado().getNomeEstado() + " (esperado: Confirmado)");
        assertEquals(PedidoEstadoConfirmado.getInstance(), pedido.getEstado());
    }

    @Test
    void deveRetornarExcecaoIndiceInvalido() {
        System.out.println("[MEMENTO] restaurarEstado(-1) -> deve lancar excecao");
        Pedido pedido = new Pedido("PED-005");
        try {
            pedido.restaurarEstado(0);
            fail();
        } catch (IllegalArgumentException e) {
            System.out.println("  -> excecao: " + e.getMessage());
            assertEquals("Indice invalido", e.getMessage());
        }
    }

    @Test
    void deveRetornarNomeEstadoCorreto() {
        System.out.println("[MEMENTO] getNomeEstado() -> cada estado retorna seu nome");
        assertEquals("Pendente",   PedidoEstadoPendente.getInstance().getNomeEstado());
        assertEquals("Confirmado", PedidoEstadoConfirmado.getInstance().getNomeEstado());
        assertEquals("EmEntrega",  PedidoEstadoEmEntrega.getInstance().getNomeEstado());
        assertEquals("Entregue",   PedidoEstadoEntregue.getInstance().getNomeEstado());
        assertEquals("Cancelado",  PedidoEstadoCancelado.getInstance().getNomeEstado());
        System.out.println("  -> todos os estados retornam nome correto");
    }

    @Test
    void devePreservarCodigoDoPedido() {
        System.out.println("[MEMENTO] getCodigo() -> codigo do pedido preservado");
        Pedido pedido = new Pedido("PED-999");
        pedido.setEstado(PedidoEstadoConfirmado.getInstance());
        System.out.println("  -> codigo: " + pedido.getCodigo());
        assertEquals("PED-999", pedido.getCodigo());
    }
}
