package day06

class Queue<T> {
    private val deque = ArrayDeque<T>()

    fun add(element: T) {
        deque.addLast(element)
    }

    fun pop(): T? {
        return deque.removeFirstOrNull()
    }

    fun isEmpty(): Boolean = deque.isEmpty()
}