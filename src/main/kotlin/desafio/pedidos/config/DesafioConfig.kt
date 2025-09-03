package desafio.pedidos.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Configuration

@Configuration
@ConfigurationProperties(prefix = "desafio")
class DesafioConfig {
    lateinit var delayms: String
}
