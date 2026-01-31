@Service
class QuestionnaireService(
    private val questionnaireRepository: QuestionnaireRepository,
    private val userRepository: UserRepository
) {

    fun create(
        userId: Long,
        request: CreateQuestionnaireRequest
    ): QuestionnaireResponse {

        val user = userRepository.findById(userId)
            .orElseThrow { NotFoundException("User not found") }

        if (request.type !in listOf("TEMPERAMENT", "VOCATIONAL")) {
            throw IllegalArgumentException("Invalid questionnaire type")
        }

        val questionnaire = QuestionnaireEntity(
            type = request.type,
            user = user
        )

        val saved = questionnaireRepository.save(questionnaire)
        return QuestionnaireMapper.toResponse(saved)
    }

    fun getByUser(userId: Long): List<QuestionnaireResponse> {
        if (!userRepository.existsById(userId)) {
            throw NotFoundException("User not found")
        }

        return questionnaireRepository.findByUserId(userId)
            .map(QuestionnaireMapper::toResponse)
    }

    fun getById(userId: Long, questionnaireId: Long): QuestionnaireResponse {
        val questionnaire = questionnaireRepository
            .findByIdAndUserId(questionnaireId, userId)
            ?: throw NotFoundException("Questionnaire not found")

        return QuestionnaireMapper.toResponse(questionnaire)
    }
}
