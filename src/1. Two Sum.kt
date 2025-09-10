fun main(){
    val nums = arrayOf(8, 7, 2, 5, 3, 1)
    val target = 10

    print(TwoSum.findPair(nums, target))
}

object TwoSum{
    fun findPair(nums: Array<Int>, target: Int): Pair<Int, Int>?{
        for (i in 0 until nums.size-1){
            for (j in i+1 until nums.size){
                if(nums.get(i)+nums.get(j) == target){
                    return Pair(nums.get(i), nums.get(j))
                }
            }
        }
        return null;
    }
}