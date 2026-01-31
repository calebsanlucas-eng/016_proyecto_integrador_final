@ExtendWith(MockitoExtension::class)
class AnswerServiceTest {

    @Mock
    lateinit var answerRepository: AnswerRepository

    @Mock
    lateinit var questionnaireRepository: QuestionnaireRepository

    @InjectMocks
    lateinit var answerService: AnswerService

    @Test
    fun `create answer success`() {
        val user = UserEntity(1, "Juan", "j@mail.com")
        val questionnaire = QuestionnaireEntity(1, "TEMPERAMENT", user)
        val request = CreateAnswerRequest("Q1", 3)

        whenever(questionnaireRepository.findById(1))
            .thenReturn(Optional.of(questionnaire))

        whenever(answerRepository.save(any()))
            .thenAnswer { it.arguments[0] }

        val response = answerService.create(1, request)

        assertEquals(3, response.value)
    }

    @Test
    fun `create answer invalid value throws exception`() {
        val user = UserEntity(1, "Juan", "j@mail.com")
        val questionnaire = QuestionnaireEntity(1, "TEMPERAMENT", user)
        val request = CreateAnswerRequest("Q1", 10)

        whenever(questionnaireRepository.findById(1))
            .thenReturn(Optional.of(questionnaire))

        assertThrows<IllegalArgumentException> {
            answerService.create(1, request)
        }
    }

    @Test
    fun `create answer questionnaire not found`() {
        whenever(questionnaireRepository.findById(1))
            .thenReturn(Optional.empty())

        val request = CreateAnswerRequest("Q1", 2)

        assertThrows<NotFoundException> {
            answerService.create(1, request)
        }
    }

    @Test
    fun `get answers by questionnaire success`() {
        val user = UserEntity(1, "Juan", "j@mail.com")
        val questionnaire = QuestionnaireEntity(1, "TEMPERAMENT", user)
        val answer = AnswerEntity(1, "Q1", 2, questionnaire)

        whenever(questionnaireRepository.existsById(1))
            .thenReturn(true)

        whenever(answerRepository.findByQuestionnaireId(1))
            .thenReturn(listOf(answer))

        val result = answerService.getByQuestionnaire(1)

        assertEquals(1, result.size)
    }

    @Test
    fun `get answers questionnaire not found`() {
        whenever(questionnaireRepository.existsById(1))
            .thenReturn(false)

        assertThrows<NotFoundException> {
            answerService.getByQuestionnaire(1)
        }
    }
}
