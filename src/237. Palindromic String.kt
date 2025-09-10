fun main(){
    print(PalindromicString.isPalindrome("ABCBA"))
}

object PalindromicString{
    fun isPalindrome(s: String): Boolean{
        var str: String = ""

        for (i in s.length-1 downTo 0){
            str += s.get(i);
        }

        if(s.equals(str)){
            return true
        }

        return false
    }
}