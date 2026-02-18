package renatius.config

import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component
import renatius.dto.ActivityEventDto
import renatius.service.ActivityService

@Component
class CommentEventConsumer(
    private val activityService: ActivityService) {

    @KafkaListener(
        topics = ["\${app.kafka.topics.comments}"],
        containerFactory = "kafkaListenerContainerFactory",
    )
    fun consumeComment(event: ActivityEventDto) {
        activityService.save(event)
    }
}