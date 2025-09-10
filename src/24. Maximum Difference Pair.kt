fun main() {
    val nums = arrayOf(1, 1, 1, 1, 1)
    println(MaximumDifferencePair.findMaxDiff(nums))
}

object MaximumDifferencePair{
    fun findMaxDiff(nums: Array<Int>): Int{
        var max = -1
        var min = Int.MAX_VALUE
        for(i in nums){
            if(min>i){
                min = i
            }
            else if(i-min>max && i!=min){
                print("$i $min    $max")
                max = i-min
            }
        }
        return max
    }
}