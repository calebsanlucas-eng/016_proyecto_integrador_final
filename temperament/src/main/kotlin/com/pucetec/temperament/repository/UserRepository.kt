interface UserRepository : JpaRepository<UserEntity, Long> {

    fun existsByEmail(email: String): Boolean
}
