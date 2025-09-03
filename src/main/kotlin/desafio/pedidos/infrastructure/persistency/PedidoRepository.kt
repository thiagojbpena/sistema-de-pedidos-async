package desafio.pedidos.infrastructure.persistency

import desafio.pedidos.domain.model.Pedido
import desafio.pedidos.domain.model.StatusPedido

interface PedidoRepository {
    fun salvar(pedido: Pedido): Pedido
    fun listarTodos(): List<Pedido>
    fun buscaPorId(id: String): Pedido?
    fun alterarStatus(id: String, status: StatusPedido): Pedido
}
