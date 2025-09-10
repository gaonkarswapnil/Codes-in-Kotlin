import java.util.Stack
import kotlin.math.min

fun main(){
    println(InfixToPostfix.infixToPostfix("A*(B*C+D*E)+F"))
}

object InfixToPostfix{
    fun infixToPostfix(infix: String): String {
        val stack = Stack<Char>()
        val str = StringBuilder()
        val precedence = mapOf(
            '+' to 1,
            '-' to 1,
            '*' to 2,
            '/' to 2,
            '^' to 3
        )

        for (ch in infix) {
            when {
                ch.isLetterOrDigit() -> str.append(ch)

                ch == '(' -> stack.push(ch)

                ch == ')' -> {
                    while (!stack.isEmpty() && stack.peek() != '(') {
                        str.append(stack.pop())
                    }
                    if (!stack.isEmpty() && stack.peek() == '(') {
                        stack.pop()
                    }
                }

                ch in precedence -> {
                    while (
                        !stack.isEmpty() &&
                        stack.peek() != '(' &&
                        precedence.getOrDefault(ch, 0) <= precedence.getOrDefault(stack.peek(), 0)
                    ) {
                        str.append(stack.pop())
                    }
                    stack.push(ch)
                }
            }
        }

        while (!stack.isEmpty()) {
            str.append(stack.pop())
        }

        return str.toString()
    }
}