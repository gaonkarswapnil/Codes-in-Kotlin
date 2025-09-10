import java.util.Stack

fun main(){
    println(EvaluatePostfixExpression.evalPostfix("545*+5/"))
}

object EvaluatePostfixExpression{
    fun evalPostfix(s: String): Int{
        val stack: Stack<Int> = Stack()

        for(i in s){
            if(i.isDigit()){
                stack.push(i.digitToInt())
            }else{
                var prod: Int = 0
                val first: Int = stack.pop()
                val second: Int = stack.pop()

                when(i){
                    '+' -> prod = second+first
                    '-' -> prod = second-first
                    '*' -> prod = second*first
                    '/' -> prod = second/first
                }
                stack.push(prod)
            }
        }

        return  stack.peek()

    }
}