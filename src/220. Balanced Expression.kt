fun main(){
    BalancedExpression.isBalanced("({[]})")
}

object BalancedExpression{
    fun isBalanced(str: String): Boolean{
        val stack: MutableList<Char> = mutableListOf()
        var flag: Boolean = true

        for (i in str){
            if(i=='(' || i=='[' || i=='{') {
                stack.addLast(i)
            }else{
                if(stack.isNotEmpty()){
                    when(i){
                        ')'->{
                            if (stack.last() == '('){
                                stack.removeLast()
                            }
                        }
                        ']' -> {
                            if(stack.last() == '['){
                                stack.removeLast()
                            }
                        }
                        '}' -> {
                            if(stack.last() == '{'){
                                stack.removeLast()
                            }
                        }
                    }
                }else{
                    flag = false;
                    break;
                }
            }
        }

        return if(flag && stack.isEmpty()){
            true
        }else{
            false
        }

    }
}