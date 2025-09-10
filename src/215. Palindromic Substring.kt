fun main(){
    println(PalindromicSubstring.findPalindromicSubstring("google"))
}

object PalindromicSubstring{
    fun findPalindromicSubstring(s: String): Set<String>{
        val set: MutableSet<String> = mutableSetOf()

        for (i in 0 until s.length){
            for (j in i until s.length){
                val sb: StringBuilder = StringBuilder()
                for (k in i .. j){
                    sb.append(s.get(k))
                }
                if (isPalindromicSubstring(sb.toString())){
                    set.add(sb.toString())
                }
            }
        }

        return set
    }

    private fun isPalindromicSubstring(s: String): Boolean {
        var str: String=""

        for (i in s.length-1 downTo 0){
            str += s.get(i)
        }

        if(s.equals(str)){
            return true
        }
        return false
    }
}