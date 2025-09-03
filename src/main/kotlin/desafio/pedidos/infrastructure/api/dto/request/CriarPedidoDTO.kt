package desafio.pedidos.infrastructure.api.dto.request

import desafio.pedidos.domain.model.Item

data class CriarPedidoDTO(
    val clienteId: String?,
    val itens: List<Item>?,
) {
    init {
        require(!clienteId.isNullOrBlank()) { "clienteId não pode estar vazio" }
        require(!itens.isNullOrEmpty()) { "O pedido deve conter pelo menos um item" }
    }
}
