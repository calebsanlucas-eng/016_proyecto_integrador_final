object UserMapper {
    fun toEntity(req: CreateUserRequest) =
        UserEntity(fullName = req.fullName, email = req.email)

    fun toResponse(entity: UserEntity) =
        UserResponse(entity.id, entity.fullName, entity.email)
}
