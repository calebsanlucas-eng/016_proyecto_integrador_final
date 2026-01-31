@Entity
@Table(name = "questionnaires")
data class QuestionnaireEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val type: String, // TEMPERAMENT | VOCATIONAL

    @ManyToOne
    @JoinColumn(name = "user_id")
    val user: UserEntity
)
