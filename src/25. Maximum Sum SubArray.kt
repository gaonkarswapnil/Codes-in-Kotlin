fun main(){
    val nums = arrayOf(-2, 1, -3, 4, -1, 2, 1, -5, 4)
    print(MaximumSumSubArray.findMaxSubArraySum(nums))
}

object MaximumSumSubArray{
    fun findMaxSubArraySum(nums: Array<Int>): Int{
        var sum = 0
        var max = Int.MIN_VALUE

        for (i in 0 until nums.size){
            for (j in i until nums.size){
                sum = 0;
                for (k in i .. j){
                    sum += nums.get(k);
                }
                if (sum>max){
                    max = sum;
                }
            }
        }
        return max
    }
}