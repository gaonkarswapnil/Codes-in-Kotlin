fun main(){
    val nums: Array<Int> = arrayOf(6, 0, 8, 2, 3, 0, 4, 0, 1)
    val arr = MoveZeroToEnd.reArrange(nums)
    for (i in arr){
        print("$i")
    }
}

object MoveZeroToEnd{
    fun reArrange(nums: Array<Int>): Array<Int>{

        var index = 0
        for (i in nums){
            if(i!=0){
                nums[index] = i
                index++
            }
        }
        for (i in index until nums.size){
            nums[i] = 0
        }
        return nums
    }
}