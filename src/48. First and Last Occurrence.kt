import kotlin.io.path.Path

fun main(){
    val nums = arrayOf(2, 5, 5, 5, 6, 6, 8, 9, 9, 9)
    val target = 5;

    println(FirstAndLastOccurrence.findPairs(nums, target))
}

object FirstAndLastOccurrence{
    fun findPairs(nums: Array<Int>, target: Int):Pair<Int, Int>{
        val map: MutableMap<Int, Int> = mutableMapOf()
        var low = Int.MAX_VALUE
        for (i in 0 until nums.size){
            if(nums.get(i) == target && low>i){
                low = i;
            }
            map[nums.get(i)] = map.getOrDefault(nums.get(i), -1)+1
        }

        if (map.containsKey(target)){
            return Pair(low, (low+ map.get(target)!!))
        }else{
            return Pair(-1, -1);
        }
    }
}