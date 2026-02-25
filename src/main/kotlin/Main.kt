fun main() {
    val list1 = SinglyLinkedList<Int>()
    list1.insertAtEnd(1)
    list1.insertAtEnd(3)
    list1.insertAtEnd(5)

    val list2 = SinglyLinkedList<Int>()
    list2.insertAtEnd(2)
    list2.insertAtEnd(4)
    list2.insertAtEnd(6)
    list2.insertAtEnd(8)

    val mergedList = Logic.mergeAlternating(list1, list2)

    print("Об'єднаний список: ")
    mergedList.display()
}