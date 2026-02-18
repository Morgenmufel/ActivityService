package renatius.config

import org.apache.kafka.clients.consumer.ConsumerConfig
import org.apache.kafka.common.serialization.StringDeserializer
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory
import org.springframework.kafka.core.ConsumerFactory
import org.springframework.kafka.core.DefaultKafkaConsumerFactory
import org.springframework.kafka.support.serializer.JsonDeserializer
import renatius.dto.ActivityEventDto

@Configuration
open class KafkaConsumerConfig {

    @Value("\${spring.kafka.bootstrap-servers}")
    private lateinit var bootstrapServers: String

    @Bean
    open fun consumerFactory(): ConsumerFactory<String, ActivityEventDto> {
        val props = mapOf(
            ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG to bootstrapServers,
            ConsumerConfig.GROUP_ID_CONFIG to "activity-service",
            ConsumerConfig.AUTO_OFFSET_RESET_CONFIG to "earliest"
        )

        val jsonDeserializer = JsonDeserializer(ActivityEventDto::class.java).apply {
            addTrustedPackages("*")
            setUseTypeHeaders(false)
        }

        return DefaultKafkaConsumerFactory(
            props,
            StringDeserializer(),
            jsonDeserializer
        )
    }

    @Bean
    open fun kafkaListenerContainerFactory():
            ConcurrentKafkaListenerContainerFactory<String, ActivityEventDto> {

        val factory = ConcurrentKafkaListenerContainerFactory<String, ActivityEventDto>()
        factory.consumerFactory = consumerFactory()
        return factory
    }
}