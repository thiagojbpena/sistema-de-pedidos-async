package desafio.pedidos.infrastructure.messaging.consumer

import desafio.pedidos.application.service.PedidoService
import desafio.pedidos.config.DesafioConfig
import desafio.pedidos.domain.model.Pedido
import desafio.pedidos.domain.model.StatusPedido
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.stereotype.Service

@Service
class PedidoCriadoConsumer(
    private val pedidoService: PedidoService,
    private val config: DesafioConfig
) {

    private val logger = KotlinLogging.logger {}

    @RabbitListener(queues = ["\${rabbitmq.queue}"])
    fun processarPedido(pedido: Pedido) {
        logger.info { "Mensagem recebida: $pedido" }
        Thread.sleep(config.delayms.toLong())
        pedidoService.atualizarStatus(pedido.id, StatusPedido.PROCESSADO)
        logger.info { "Pedido processado: ${pedido.id}" }
    }

}
