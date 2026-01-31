@ExtendWith(MockitoExtension::class)
class QuestionnaireServiceTest {

    @Mock
    lateinit var questionnaireRepository: QuestionnaireRepository

    @Mock
    lateinit var userRepository: UserRepository

    @InjectMocks
    lateinit var questionnaireService: QuestionnaireService

    @Test
    fun `create questionnaire success`() {
        val user = UserEntity(1, "Juan", "j@mail.com")
        val request = CreateQuestionnaireRequest("TEMPERAMENT")

        whenever(userRepository.findById(1))
            .thenReturn(Optional.of(user))

        whenever(questionnaireRepository.save(any()))
            .thenAnswer { it.arguments[0] }

        val response = questionnaireService.create(1, request)

        assertEquals("TEMPERAMENT", response.type)
        assertEquals(1, response.userId)
    }

    @Test
    fun `create questionnaire invalid type throws exception`() {
        val user = UserEntity(1, "Juan", "j@mail.com")

        whenever(userRepository.findById(1))
            .thenReturn(Optional.of(user))

        val request = CreateQuestionnaireRequest("INVALID")

        assertThrows<IllegalArgumentException> {
            questionnaireService.create(1, request)
        }
    }

    @Test
    fun `create questionnaire user not found`() {
        whenever(userRepository.findById(1))
            .thenReturn(Optional.empty())

        val request = CreateQuestionnaireRequest("TEMPERAMENT")

        assertThrows<NotFoundException> {
            questionnaireService.create(1, request)
        }
    }

    @Test
    fun `get questionnaires by user success`() {
        val user = UserEntity(1, "Juan", "j@mail.com")
        val q = QuestionnaireEntity(1, "VOCATIONAL", user)

        whenever(userRepository.existsById(1)).thenReturn(true)
        whenever(questionnaireRepository.findByUserId(1))
            .thenReturn(listOf(q))

        val result = questionnaireService.getByUser(1)

        assertEquals(1, result.size)
    }

    @Test
    fun `get questionnaires user not found`() {
        whenever(userRepository.existsById(1)).thenReturn(false)

        assertThrows<NotFoundException> {
            questionnaireService.getByUser(1)
        }
    }

    @Test
    fun `get questionnaire by id success`() {
        val user = UserEntity(1, "Juan", "j@mail.com")
        val q = QuestionnaireEntity(1, "TEMPERAMENT", user)

        whenever(
            questionnaireRepository.findByIdAndUserId(1, 1)
        ).thenReturn(q)

        val result = questionnaireService.getById(1, 1)

        assertEquals(1, result.id)
    }

    @Test
    fun `get questionnaire by id not found`() {
        whenever(
            questionnaireRepository.findByIdAndUserId(1, 1)
        ).thenReturn(null)

        assertThrows<NotFoundException> {
            questionnaireService.getById(1, 1)
        }
    }
}
