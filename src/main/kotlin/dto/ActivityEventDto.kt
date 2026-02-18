package renatius.dto

import java.time.LocalDateTime

data class ActivityEventDto(
    val userId: String,
    val imageId: String,
    val createdAt: LocalDateTime?,
    val status: String,
    val type: String)
