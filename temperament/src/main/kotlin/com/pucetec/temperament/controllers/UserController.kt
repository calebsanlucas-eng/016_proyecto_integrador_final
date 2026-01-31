@RestController
@RequestMapping("/users")
class UserController(private val service: UserService) {

    @PostMapping
    fun create(@RequestBody req: CreateUserRequest) =
        service.create(req)

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long) =
        service.getById(id)
}
