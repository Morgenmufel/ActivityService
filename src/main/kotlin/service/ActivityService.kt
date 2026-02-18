package renatius.service

import org.springframework.stereotype.Service
import renatius.dto.ActivityEventDto
import renatius.model.Activity
import renatius.repository.ActivityRepository
import java.time.Instant
import java.time.ZoneOffset
import java.util.UUID

@Service
class ActivityService(private val repository: ActivityRepository) {
    fun save(event: ActivityEventDto): Activity {
        val userId = try {
            UUID.fromString(event.userId)
        } catch (e: IllegalArgumentException) {
            throw IllegalArgumentException("Invalid UUID: ${event.userId}")
        }

        val activity = Activity(
            userId = userId,
            imageId = event.imageId,
            createdAt = event.createdAt
                ?.toInstant(ZoneOffset.UTC)
                ?: Instant.now(),
            status = event.status,
            type = event.type
        )
        return repository.save(activity)
    }
}
