package com.fr.emotions.service

import com.fr.emotions.dto.UserDTO
import com.fr.emotions.mapper.UserMapper
import com.fr.emotions.repository.UserRepository
import com.fr.emotions.response.UserResponse
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository,
    private val userMapper: UserMapper
) {

    fun createUser(user: UserDTO): UserResponse {
        if (userRepository.findByEmail(user.email) != null) {
            throw IllegalArgumentException("Email já cadastrado.")
        }
        return userMapper.toResponse(
            userRepository.save(userMapper.toEntity(user))
        )
    }

    fun listUsers(): List<UserResponse> = userRepository.findAll().map {
        user -> userMapper.toResponse(user)
    }

    fun deleteUser(id: Long) = userRepository.deleteById(id)
}