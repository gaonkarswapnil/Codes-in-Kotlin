fun main(){
    val nums = arrayOf(1, 4, 2, -1, 6, 5)
    println(SmallestMissingNumber2.findSmallestMissingNumber(nums))
}

object SmallestMissingNumber2{
    fun findSmallestMissingNumber(nums: Array<Int>): Int{
        var index: Int = 1
        val set: MutableSet<Int> = mutableSetOf()
        for (i in nums){
            set.add(i);
        }

        while (set.contains(index)){
            index++;
        }
        return index
    }
}