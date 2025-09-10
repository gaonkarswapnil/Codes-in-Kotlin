fun main(){
    val s = ConstructStack()
    println("Empty "+s.isEmpty());
    s.push(6);
    s.push(7);
    s.push(8);
    s.push(5);
    s.push(3);
    println("peek "+s.peek());
    println("Pop "+s.pop());
    s.push(10);
    println("peek "+s.peek());
    println("Pop "+s.pop());
    println("peek "+s.peek());
    println("Pop "+s.pop());
    println("Empty "+s.isEmpty());
    println("Size "+s.stackSize());
}

class ConstructStack{
    val stack: Array<Int?> = arrayOfNulls(1000)
    var counter: Int = -1

    fun push(value: Int){
        if(stackSize()>=1000){
            println("Stack is full")
        }else{
            counter++;
            stack[counter] = value
        }
    }

    fun pop(): Int{
        return if (isEmpty()){
            -1
        }else{
            val value= stack.get(counter)!!
            counter--

            value
        }
    }

    fun peek(): Int{
        return if (isEmpty()){
            -1
        }else{
            stack.get(counter)!!
        }
    }

    fun isEmpty(): Boolean{
        return if(counter == -1){
            true
        }else{
            false
        }
    }

    fun stackSize(): Int{
        return if(isEmpty()){
            -1
        }else{
            counter+1
        }
    }
}