interface QuestionnaireRepository :
    JpaRepository<QuestionnaireEntity, Long> {

    fun findByUserId(userId: Long): List<QuestionnaireEntity>

    fun findByIdAndUserId(
        id: Long,
        userId: Long
    ): QuestionnaireEntity?
}
