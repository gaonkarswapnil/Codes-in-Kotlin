fun main(){
    val nums = arrayOf(0, 1, 2, 6, 9, 11, 15)
    println(SmallestMissingNumber.findSmallestMissingNumber(nums))
}

object SmallestMissingNumber{
    fun findSmallestMissingNumber(nums: Array<Int>): Int{
        for (i in 0 until nums.size){
            if(i!=nums.get(i)){
                return i;
            }
        }
        return nums.size
    }
}