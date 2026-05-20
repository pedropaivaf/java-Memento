package pedido;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private String codigo;
    private PedidoEstado estado;
    private List<PedidoEstado> historico = new ArrayList<>();

    public Pedido(String codigo) {
        this.codigo = codigo;
    }

    public PedidoEstado getEstado() {
        return this.estado;
    }

    public void setEstado(PedidoEstado estado) {
        this.estado = estado;
        this.historico.add(estado);
    }

    public void restaurarEstado(int indice) {
        if (indice < 0 || indice > this.historico.size() - 1) {
            throw new IllegalArgumentException("Indice invalido");
        }
        this.estado = this.historico.get(indice);
    }

    public List<PedidoEstado> getHistorico() {
        return this.historico;
    }

    public String getCodigo() {
        return codigo;
    }
}
