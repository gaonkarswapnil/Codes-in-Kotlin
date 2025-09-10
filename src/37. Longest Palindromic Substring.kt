fun main(){
    val substring = LongestPalindromicSubString.longestPalindromicSubString("bananas")
    println(substring)
}

object LongestPalindromicSubString{

    fun longestPalindromicSubString(s: String): String{
        var max = Int.MIN_VALUE;
        var sum = 0;
        var str: String = ""
        for (i in 0 until s.length){
            for (j in i until s.length){
                val sb = StringBuilder();
                sum = 0
                for (k in i .. j){
                    sb.append(s.get(k))
                    sum+=1;
                }
                if (checkPalindrome(sb.toString()) && max<sum){
                    max = sum
                    str = sb.toString()
                }
            }
        }
        return str
    }

    private fun checkPalindrome(str: String): Boolean{
        val sb = StringBuilder()
        for (i in str.length-1 downTo 0){
            sb.append(str.get(i))
        }
        if (str.equals(sb.toString())){
            return true
        }else{
            return false;
        }
    }

}