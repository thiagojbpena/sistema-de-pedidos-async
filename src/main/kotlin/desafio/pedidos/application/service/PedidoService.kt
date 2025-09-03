package desafio.pedidos.application.service

import desafio.pedidos.infrastructure.api.dto.request.CriarPedidoDTO
import desafio.pedidos.infrastructure.messaging.producer.PedidoCriadoProducer
import desafio.pedidos.domain.model.Pedido
import desafio.pedidos.domain.model.StatusPedido
import desafio.pedidos.infrastructure.persistency.PedidoRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.util.*

@Service
class PedidoService(
    private val pedidoRepository: PedidoRepository,
    private val producer: PedidoCriadoProducer
) {
    fun criarPedido(pedidoDTO: CriarPedidoDTO): Pedido {
        val (clienteId, itens) = pedidoDTO
        val dataAtual: LocalDateTime = LocalDateTime.now()
        val pedido = Pedido(
            id = UUID.randomUUID().toString(),
            clienteId = clienteId!!,
            itens = itens!!,
            status = StatusPedido.PENDENTE,
            createdAt = dataAtual,
            updatedAt = dataAtual,
        )
        val pedidoSalvo = pedidoRepository.salvar(pedido)
        producer.enviarParaFila(pedidoSalvo)
        return pedidoSalvo
    }

    fun buscarPedido(id: String): Pedido {
        return pedidoRepository.buscaPorId(id)
            ?: throw IllegalArgumentException("Pedido não encontrado")
    }

    fun listarPedidos(): List<Pedido> = pedidoRepository.listarTodos()

    fun atualizarStatus(id: String, status: StatusPedido): Pedido {
        return pedidoRepository.alterarStatus(id, status)
    }
}
