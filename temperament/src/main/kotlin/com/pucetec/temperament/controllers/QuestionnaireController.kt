@RestController
@RequestMapping("/users/{userId}/questionnaires")
class QuestionnaireController(
    private val questionnaireService: QuestionnaireService
) {

    @PostMapping
    fun createQuestionnaire(
        @PathVariable userId: Long,
        @RequestBody request: CreateQuestionnaireRequest
    ): QuestionnaireResponse =
        questionnaireService.create(userId, request)

    @GetMapping
    fun getQuestionnairesByUser(
        @PathVariable userId: Long
    ): List<QuestionnaireResponse> =
        questionnaireService.getByUser(userId)

    @GetMapping("/{questionnaireId}")
    fun getById(
        @PathVariable userId: Long,
        @PathVariable questionnaireId: Long
    ): QuestionnaireResponse =
        questionnaireService.getById(userId, questionnaireId)
}
