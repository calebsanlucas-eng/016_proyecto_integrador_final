interface AnswerRepository :
    JpaRepository<AnswerEntity, Long> {

    fun findByQuestionnaireId(
        questionnaireId: Long
    ): List<AnswerEntity>
}
