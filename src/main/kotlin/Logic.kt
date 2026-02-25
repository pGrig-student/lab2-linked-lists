class Logic {
    companion object {
        fun <T> mergeAlternating(list1: SinglyLinkedList<T>, list2: SinglyLinkedList<T>): SinglyLinkedList<T> {
            val result = SinglyLinkedList<T>()


            var p1 = list1.getHeadNode()
            var p2 = list2.getHeadNode()

            while (p1 != null || p2 != null) {
                if (p1 != null) {
                    result.insertAtEnd(p1.data)
                    p1 = p1.next
                }

                if (p2 != null) {
                    result.insertAtEnd(p2.data)
                    p2 = p2.next
                }
            }

            return result
        }
    }
}