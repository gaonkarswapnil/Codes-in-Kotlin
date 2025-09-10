fun main(){
    val X = "silent"
    val Y = "listen"
    println(CheckAnagram.isAnagram(X, Y))
}

object CheckAnagram{

    fun isAnagram(X: String, Y: String): Boolean{
        if(X.length == Y.length) {

            val list: MutableList<Char> = mutableListOf()

            for (i in 0 until X.length) {
                list.add(X.get(i))
            }
            for (i in 0 until Y.length) {
                list.remove(Y.get(i))
            }

            return list.isEmpty()
        }
        return false
    }

}