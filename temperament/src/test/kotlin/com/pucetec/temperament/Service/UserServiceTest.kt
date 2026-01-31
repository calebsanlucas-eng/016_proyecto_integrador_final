@ExtendWith(MockitoExtension::class)
class UserServiceTest {

    @Mock
    lateinit var userRepository: UserRepository

    @InjectMocks
    lateinit var userService: UserService

    @Test
    fun `create user success`() {
        val request = CreateUserRequest("Juan Perez", "juan@mail.com")
        val entity = UserEntity(1, "Juan Perez", "juan@mail.com")

        whenever(userRepository.existsByEmail(request.email)).thenReturn(false)
        whenever(userRepository.save(any())).thenReturn(entity)

        val response = userService.create(request)

        assertEquals(1, response.id)
        assertEquals("Juan Perez", response.fullName)
    }

    @Test
    fun `create user with empty name throws exception`() {
        val request = CreateUserRequest("", "a@mail.com")

        assertThrows<IllegalArgumentException> {
            userService.create(request)
        }
    }

    @Test
    fun `create user with duplicated email throws exception`() {
        val request = CreateUserRequest("Ana", "ana@mail.com")

        whenever(userRepository.existsByEmail(request.email)).thenReturn(true)

        assertThrows<IllegalArgumentException> {
            userService.create(request)
        }
    }

    @Test
    fun `get user by id success`() {
        val entity = UserEntity(1, "Luis", "l@mail.com")

        whenever(userRepository.findById(1))
            .thenReturn(Optional.of(entity))

        val response = userService.getById(1)

        assertEquals("Luis", response.fullName)
    }

    @Test
    fun `get user not found throws exception`() {
        whenever(userRepository.findById(1))
            .thenReturn(Optional.empty())

        assertThrows<NotFoundException> {
            userService.getById(1)
        }
    }
}
