import java.util.Stack

fun main(){
    print(ReverseText.reverseText("Technical Interview Preparation"))
}

object ReverseText{
    fun reverseText(s: String): String{
        val stack = Stack<String>()
        val arrStr = s.split(" ")
        var str = ""

        for (i in arrStr){
            stack.push(i)
        }
        while(!stack.isEmpty()){
            if(stack.size==1){
                str += stack.pop();
            }else{
                str += stack.pop()+" ";
            }
        }
        return str;
    }

}
