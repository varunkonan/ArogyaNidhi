package com.example.arogyanidhi.data.repository

import com.example.arogyanidhi.domain.model.UserProfile
import com.example.arogyanidhi.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor() : UserRepository {

    private val _profiles = MutableStateFlow<Map<String, UserProfile>>(emptyMap())
    
    override fun getUserProfile(uid: String): Flow<UserProfile?> {
        return _profiles.map { map ->
            map[uid] ?: UserProfile(uid = uid, name = "Dummy User", email = "dummy@example.com")
        }
    }

    override suspend fun saveUserProfile(userProfile: UserProfile): Result<Unit> {
        val currentMap = _profiles.value.toMutableMap()
        currentMap[userProfile.uid] = userProfile
        _profiles.value = currentMap
        return Result.success(Unit)
    }

    override suspend fun uploadProfileImage(uid: String, imageBytes: ByteArray): Result<String> {
        return Result.success("https://dummy-image-url.com")
    }
}
