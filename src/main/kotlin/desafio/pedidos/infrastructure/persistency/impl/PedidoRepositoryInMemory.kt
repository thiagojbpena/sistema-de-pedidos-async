package desafio.pedidos.infrastructure.persistency.impl

import desafio.pedidos.domain.model.Pedido
import desafio.pedidos.domain.model.StatusPedido
import desafio.pedidos.infrastructure.persistency.PedidoRepository
import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap

@Repository
class PedidoRepositoryInMemory : PedidoRepository {
    private val pedidos: MutableMap<String, Pedido> = ConcurrentHashMap()

    override fun salvar(pedido: Pedido): Pedido {
        pedidos[pedido.id] = pedido
        return pedido
    }

    override fun listarTodos(): List<Pedido> = pedidos.values.toList()

    override fun buscaPorId(id: String): Pedido? = pedidos[id]

    override fun alterarStatus(id: String, status: StatusPedido): Pedido {
        val pedido = pedidos[id] ?: throw IllegalArgumentException("Pedido não existente")
        val pedidoAtualizado = pedido.atualizarStatus(status)
        pedidos[id] = pedidoAtualizado
        return pedidoAtualizado
    }
}
