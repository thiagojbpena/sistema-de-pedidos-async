package desafio.pedidos.domain.model

import java.math.BigDecimal
import java.time.LocalDateTime

data class Pedido(
    val id: String,
    val clienteId: String,
    val itens: List<Item>,
    val status: StatusPedido,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
) {
    init {
        require(itens.isNotEmpty()) { "O pedido deve conter pelo menos um item." }
        require(clienteId.isNotBlank()) { "clienteID não pode estar vazio" }
    }

    val valorTotal: BigDecimal = itens.sumOf { it.quantidade!!.toBigDecimal() * it.precoUnitario!! }

    fun atualizarStatus(status: StatusPedido): Pedido {
        return copy(status = status, updatedAt = LocalDateTime.now())
    }
}
