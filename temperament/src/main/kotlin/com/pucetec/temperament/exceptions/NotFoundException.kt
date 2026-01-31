if (!userRepository.existsById(userId)) {
    throw NotFoundException("User not found")
}
