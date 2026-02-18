package renatius.repository

import org.springframework.data.mongodb.repository.MongoRepository
import renatius.model.Activity
import java.util.UUID

interface ActivityRepository : MongoRepository<Activity, UUID> {

    fun findByUserIdAndImageId(userId: UUID,
                                      imageId: String): List<Activity>

}