package renatius.config

import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component
import renatius.dto.ActivityEventDto
import renatius.service.ActivityService

@Component
class LikeEventConsumer(
    private val activityService: ActivityService) {

    @KafkaListener(
        topics = ["\${app.kafka.topics.likes}"],
        containerFactory = "kafkaListenerContainerFactory",
    )
    fun consumeLike(event: ActivityEventDto){
        activityService.save(event)
    }
}