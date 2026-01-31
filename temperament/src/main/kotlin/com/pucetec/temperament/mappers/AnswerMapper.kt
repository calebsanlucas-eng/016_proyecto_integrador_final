object AnswerMapper {

    fun toResponse(entity: AnswerEntity) =
        AnswerResponse(
            id = entity.id,
            question = entity.question,
            value = entity.value,
            questionnaireId = entity.questionnaire.id
        )
}
