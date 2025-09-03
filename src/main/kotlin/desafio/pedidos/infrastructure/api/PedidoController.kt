package desafio.pedidos.infrastructure.api

import desafio.pedidos.application.service.PedidoService
import desafio.pedidos.domain.model.Pedido
import desafio.pedidos.domain.model.StatusPedido
import desafio.pedidos.infrastructure.api.dto.request.CriarPedidoDTO
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/pedidos")
class PedidoController(
    private val pedidoService: PedidoService,
) {

    private val logger = KotlinLogging.logger {}

    @PostMapping
    fun criarPedido(@RequestBody pedidoDTO: CriarPedidoDTO): ResponseEntity<out Any?> {
        try {
            val pedidoCriado = pedidoService.criarPedido(pedidoDTO)
            return ResponseEntity.ok("Pedido com id ${pedidoCriado.id} criado com sucesso")
        } catch (e: Exception) {
            logger.error { e }
            return ResponseEntity.badRequest().body(
                mapOf("error" to e.message)
            )
        }
    }

    @GetMapping("/{id}")
    fun consultarStatusPedido(@PathVariable id: String): ResponseEntity<StatusPedido> {
        return ResponseEntity.ok(pedidoService.buscarPedido(id).status)
    }

    @GetMapping
    fun listarPedidos(): ResponseEntity<List<Pedido>> {
        return ResponseEntity.ok(pedidoService.listarPedidos())
    }

}
