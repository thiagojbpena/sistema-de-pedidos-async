package desafio.pedidos.infrastructure.messaging.config

import org.springframework.amqp.core.Binding
import org.springframework.amqp.core.BindingBuilder
import org.springframework.amqp.core.Queue
import org.springframework.amqp.core.TopicExchange
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter
import org.springframework.amqp.support.converter.MessageConverter
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
@ConfigurationProperties("rabbitmq")
class RabbitMQConfig {

    lateinit var queue: String
    lateinit var exchange: String
    lateinit var routingKey: String

    @Bean
    fun queue(): Queue = Queue(queue)

    @Bean
    fun exchange(): TopicExchange = TopicExchange(exchange)

    @Bean
    fun binding(): Binding {
        return BindingBuilder
            .bind(queue())
            .to(exchange())
            .with(routingKey)
    }

    @Bean
    fun converter(): MessageConverter = Jackson2JsonMessageConverter()

}
