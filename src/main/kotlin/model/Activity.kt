package renatius.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.time.Instant
import java.util.UUID

@Document(collection = "activity")
data class Activity(
    @Id
    val id: UUID = UUID.randomUUID(),
    val userId: UUID,
    val imageId: String,
    val createdAt: Instant = Instant.now(),
    val status: String,
    val type: String
)