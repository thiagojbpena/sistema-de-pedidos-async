package desafio.pedidos.infrastructure.messaging.producer

import desafio.pedidos.domain.model.Pedido
import desafio.pedidos.infrastructure.messaging.config.RabbitMQConfig
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.stereotype.Service

@Service
class PedidoCriadoProducer(
    private val config: RabbitMQConfig,
    private val rabbitTemplate: RabbitTemplate,
) {
    private val logger = KotlinLogging.logger {}

    fun enviarParaFila(pedido: Pedido) {
        rabbitTemplate.convertAndSend(config.exchange, config.routingKey, pedido)
        logger.info { "Pedido criado: $pedido" }
    }
}
