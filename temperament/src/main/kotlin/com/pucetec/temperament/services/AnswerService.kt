@Service
class AnswerService(
    private val answerRepository: AnswerRepository,
    private val questionnaireRepository: QuestionnaireRepository
) {

    fun create(
        questionnaireId: Long,
        request: CreateAnswerRequest
    ): AnswerResponse {

        val questionnaire = questionnaireRepository.findById(questionnaireId)
            .orElseThrow { NotFoundException("Questionnaire not found") }

        if (request.value !in 1..4) {
            throw IllegalArgumentException("Value must be between 1 and 4")
        }

        val answer = AnswerEntity(
            question = request.question,
            value = request.value,
            questionnaire = questionnaire
        )

        val saved = answerRepository.save(answer)
        return AnswerMapper.toResponse(saved)
    }

    fun getByQuestionnaire(questionnaireId: Long): List<AnswerResponse> {
        if (!questionnaireRepository.existsById(questionnaireId)) {
            throw NotFoundException("Questionnaire not found")
        }

        return answerRepository.findByQuestionnaireId(questionnaireId)
            .map(AnswerMapper::toResponse)
    }
}
