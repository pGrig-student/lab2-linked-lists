// Node class using data class for conciseness
data class Node<T>(
    var data: T,
    var next: Node<T>? = null
)