class SinglyLinkedList<T> {
    private var head: Node<T>? = null
    private var size: Int = 0

    fun getHeadNode(): Node<T>? {
        return head
    }

    // Check if list is empty
    fun isEmpty(): Boolean = head == null

    // Get the size of the list
    fun getSize(): Int = size

    // 1. Insert at Beginning - O(1)
    fun insertAtBeginning(data: T) {
        val newNode = Node(data, head)
        head = newNode
        size++
    }

    // 2. Insert at End - O(n)
    fun insertAtEnd(data: T) {
        val newNode = Node(data)
        if (head == null) {
            head = newNode
            size++
            return
        }
        var current = head
        while (current?.next != null) {
            current = current.next
        }
        current?.next = newNode
        size++
    }

    // 3. Insert at Position - O(n)
    fun insertAtPosition(data: T, position: Int) {
        require(position in 0..size) { "Invalid position" }
        if (position == 0) {
            insertAtBeginning(data)
            return
        }
        val newNode = Node(data)
        var current = head
        var count = 0
        while (count < position - 1 && current != null) {
            current = current.next
            count++
        }
        newNode.next = current?.next
        current?.next = newNode
        size++
    }

    // 4. Delete at Beginning - O(1)
    fun deleteAtBeginning(): T? {
        if (head == null) return null
        val data = head?.data
        head = head?.next
        size--
        return data
    }

    // 5. Delete by Value - O(n)
    fun delete(key: T): Boolean {
        if (head == null) return false

        // If head needs to be deleted
        if (head?.data == key) {
            head = head?.next
            size--
            return true
        }

        var current = head
        while (current?.next != null && current.next?.data != key) {
            current = current.next
        }

        return if (current?.next != null) {
            current.next = current.next?.next
            size--
            true
        } else {
            false
        }
    }

    // 6. Delete at Position - O(n)
    fun deleteAtPosition(position: Int): T? {
        require(position in 0..<size) { "Invalid position" }
        if (position == 0) {
            return deleteAtBeginning()
        }

        var current = head
        var count = 0
        while (count < position - 1 && current != null) {
            current = current.next
            count++
        }

        val data = current?.next?.data
        current?.next = current?.next?.next
        size--
        return data
    }

    // 7. Search - O(n)
    fun search(key: T): Boolean {
        var current = head
        while (current != null) {
            if (current.data == key) return true
            current = current.next
        }
        return false
    }

    // 8. Get element at position - O(n)
    fun get(position: Int): T? {
        require(position in 0..<size) { "Invalid position" }
        var current = head
        var count = 0
        while (count < position && current != null) {
            current = current.next
            count++
        }
        return current?.data
    }

    // 9. Reverse the list - O(n)
    fun reverse() {
        var prev: Node<T>? = null
        var current = head
        var next: Node<T>?

        while (current != null) {
            next = current.next
            current.next = prev
            prev = current
            current = next
        }
        head = prev
    }

    // 10. Display/Traverse - O(n)
    fun display() {
        if (head == null) {
            println("List is empty")
            return
        }
        var current = head
        val result = buildString {
            while (current != null) {
                append("${current.data}")
                if (current.next != null) append("→")
                current = current.next
            }
            append("null")
        }
        println(result)
    }

    // Convert to list for easy viewing
    fun toList(): List<T> {
        val result = mutableListOf<T>()
        var current = head
        while (current != null) {
            result.add(current.data)
            current = current.next
        }
        return result
    }

    // Clear the list
    fun clear() {
        head = null
        size = 0
    }
}