fun main(){
    val s = ConstructQueue()
    s.enqueue(6)
    s.enqueue(5)
    s.enqueue(7)
    println(s.isEmpty())
    println(s.size())
    println(s.peek())
    println(s.dequeue())
    println(s.peek())
    println(s.dequeue())
    println(s.peek())
    println(s.dequeue())
    println(s.isEmpty())
    println(s.size())
}

class ConstructQueue{
    private val stack: Array<Int?> = arrayOfNulls(1000)
    var front: Int = 0
    var rear: Int = 0

    fun enqueue(value: Int){
        stack[rear] = value
        rear++
    }

    fun dequeue(): Int{
        if(isEmpty()){
            return -1
        }
        val value = stack[front]
        front++
        return value!!
    }

    fun peek(): Int{
        if (isEmpty()){
            return -1
        }else{
            return stack[rear-1]!!
        }
    }

    fun size(): Int{
        return rear-front;
    }

    fun isEmpty(): Boolean{
        return (rear-front) == 0
    }
}