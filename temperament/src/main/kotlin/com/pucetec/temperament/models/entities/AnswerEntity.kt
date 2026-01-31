@Entity
@Table(name = "answers")
data class AnswerEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val question: String,

    @Column(nullable = false)
    val value: Int,

    @ManyToOne
    @JoinColumn(name = "questionnaire_id")
    val questionnaire: QuestionnaireEntity
)
