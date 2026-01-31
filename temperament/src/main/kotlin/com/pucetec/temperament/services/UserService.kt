@Service
class UserService(
    private val userRepository: UserRepository
) {

    fun create(request: CreateUserRequest): UserResponse {
        if (request.fullName.isBlank()) {
            throw IllegalArgumentException("Full name is required")
        }

        if (userRepository.existsByEmail(request.email)) {
            throw IllegalArgumentException("Email already exists")
        }

        val user = userRepository.save(
            UserMapper.toEntity(request)
        )

        return UserMapper.toResponse(user)
    }

    fun getById(id: Long): UserResponse {
        val user = userRepository.findById(id)
            .orElseThrow { NotFoundException("User not found") }

        return UserMapper.toResponse(user)
    }
}
