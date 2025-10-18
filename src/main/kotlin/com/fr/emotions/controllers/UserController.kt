package com.fr.emotions.controllers

import com.fr.emotions.dto.UserDTO
import com.fr.emotions.response.UserResponse
import com.fr.emotions.service.UserService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/user")
class UserController (
    private val userService: UserService
) {
    @PostMapping
    fun createUser(@RequestBody userDTO: UserDTO): ResponseEntity<UserResponse> {
        return try {
            val newUser = userService.createUser(userDTO)
            ResponseEntity.ok(newUser)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @GetMapping
    fun listUsers(): ResponseEntity<List<UserResponse>> {
        val usuarios = userService.listUsers()
        return ResponseEntity.ok(usuarios)
    }

    @DeleteMapping("/{id}")
    fun deleteUser(@PathVariable id: Long): ResponseEntity<Unit> {
        userService.deleteUser(id)
        return ResponseEntity.noContent().build()
    }
}