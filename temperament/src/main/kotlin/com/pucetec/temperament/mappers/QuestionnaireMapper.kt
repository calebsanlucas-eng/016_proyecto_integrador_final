object QuestionnaireMapper {

    fun toResponse(entity: QuestionnaireEntity) =
        QuestionnaireResponse(
            id = entity.id,
            type = entity.type,
            userId = entity.user.id
        )
}
