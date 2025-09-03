package desafio.pedidos.domain.model

import java.math.BigDecimal

data class Item(
    val nome: String?,
    val quantidade: Int?,
    val precoUnitario: BigDecimal?,
) {
    init {
        require(!nome.isNullOrBlank()) { "O nome do item não pode ser vazio" }
        require(quantidade != null && quantidade > 0) { "Quantidade deve ser um número positivo" }
        require(precoUnitario != null && precoUnitario > BigDecimal.ZERO) { "precoUnitario deve ser um número positivo" }
    }
}
