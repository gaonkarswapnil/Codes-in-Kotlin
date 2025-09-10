fun main(){
    val nums = arrayOf(2, 5, 5, 5, 6, 6, 8, 9, 9, 9)
    val target = 10;
    println(CountOccurrence.countOccurrence(nums, target))
}

object CountOccurrence{
    fun countOccurrence(nums: Array<Int>, target: Int): Int{
        val map: MutableMap<Int, Int> = mutableMapOf();

        for (i in nums){
            map[i] = map.getOrDefault(i, 0)+1
        }

        return map.get(target)?: 0
    }
}