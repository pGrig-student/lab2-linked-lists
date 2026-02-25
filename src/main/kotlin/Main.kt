import java.io.File


fun readListFromFile(filename: String): SinglyLinkedList<Int> {
    val list = SinglyLinkedList<Int>()
    try {
        val fileContent = File(filename).readText().trim()

        if (fileContent.isNotEmpty()) {
            val stringNumbers = fileContent.split(" ")

            for (str in stringNumbers) {
                list.insertAtEnd(str.toInt())
            }
        }
        println("Файл '$filename' успішно прочитано.")
    } catch (e: Exception) {
        println("Помилка читання файлу '$filename'. Перевірте, чи він існує. Деталі: ${e.message}")
    }
    return list
}

fun main() {
    println("=== Лабораторна робота №2. Зв'язні списки ===")

    val list1 = readListFromFile("list1.txt")
    val list2 = readListFromFile("list2.txt")

    print("Список 1: ")
    list1.display()

    print("Список 2: ")
    list2.display()

    println("\nВиконуємо об'єднання списків...")
    val mergedList = Logic.mergeAlternating(list1, list2)

    print("Результат: ")
    mergedList.display()
}