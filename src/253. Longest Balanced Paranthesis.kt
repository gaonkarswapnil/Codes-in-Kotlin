import java.util.Stack

fun main(){
    println(LongestBalancedParanthesis.findLength("(()())(()"))
}

object LongestBalancedParanthesis{
    fun findLength(s: String): Int{
        val stack: Stack<Int> = Stack()
        var count: Int
        var max: Int = 0;
        stack.push(-1);
        for (i in 0 until s.length){
            if(s.get(i) == '('){
                stack.push(i)
            }else{
                stack.pop()

                while (stack.isEmpty){
                    stack.push(i)
                    continue
                }

                count =i-stack.peek();
                if(max<count){
                    max = count;
                }
            }
        }

        return max;
    }
}