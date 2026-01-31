@RestController
@RequestMapping("/questionnaires/{questionnaireId}/answers")
class AnswerController(
    private val answerService: AnswerService
) {

    @PostMapping
    fun createAnswer(
        @PathVariable questionnaireId: Long,
        @RequestBody request: CreateAnswerRequest
    ): AnswerResponse =
        answerService.create(questionnaireId, request)

    @GetMapping
    fun getAnswersByQuestionnaire(
        @PathVariable questionnaireId: Long
    ): List<AnswerResponse> =
        answerService.getByQuestionnaire(questionnaireId)
}
