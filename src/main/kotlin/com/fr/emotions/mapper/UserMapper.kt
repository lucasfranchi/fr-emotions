package com.fr.emotions.mapper

import com.fr.emotions.dto.UserDTO
import com.fr.emotions.model.User
import com.fr.emotions.response.UserResponse
import org.mapstruct.Mapper
import org.mapstruct.Mapping

@Mapper(componentModel = "spring")
interface UserMapper {
    fun toDto(entity: User): UserDTO
    @Mapping(target = "id", ignore = true)
    fun toEntity(dto: UserDTO): User
    fun toResponse(entity: User): UserResponse
}