import java.util.Stack

fun main(){
    println(DuplicateParenthesis.hasDuplicateParenthesis("((x+y)+(z))"))
}

object DuplicateParenthesis{
    fun hasDuplicateParenthesis(s: String): Boolean{
        val stack: Stack<Char> = Stack();
        for (i in s){
            if (i!=')'){
                stack.push(i)
            }
            else{
                if(stack.peek() == '('){
                    return true
                }

                while(stack.peek() != '(') {
                    stack.pop()
                }
                stack.pop()
            }
        }
        return false
    }
}