# Versionamento de Pedidos de E-commerce

Sistema que registra o histórico de estados de um pedido e permite restaurar qualquer versão anterior — como um "desfazer" para o ciclo de vida de compras.

## Domínio

Um pedido passa por estados: Pendente → Confirmado → EmEntrega → Entregue. Pode ser cancelado em qualquer ponto. O sistema guarda cada transição em um histórico e permite voltar a qualquer estado anterior pelo índice.

## Padrão aplicado

**Memento** — a classe `Pedido` mantém uma lista interna (`historico`) que age como os mementos: cada `setEstado()` salva o estado atual. O método `restaurarEstado(indice)` recupera qualquer ponto do histórico sem expor a estrutura interna do objeto.

Os estados (`PedidoEstado`) são Singletons implementados como interface com cinco classes concretas.

## Como rodar

```bash
cd java-Memento
mvn test
```

7 testes passando.

## Diagrama de classes

![Diagrama de Classes](DiagramaDeClasses.png)
