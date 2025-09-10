fun main(){
    val nums =  arrayOf(-4, -4, -4, -2, 0, 1, 3)
    val target = 0;
    println(SearchSortedArray.findIndex(nums, target))
}

object SearchSortedArray{
    fun findIndex(nums: Array<Int>, target: Int): Int{
        var low = 0
        var high = nums.size-1

        while (low<=high){
            var mid = (low+high)/2
            if(nums.get(mid) == target){
                return mid
            }
            else if (nums.get(mid)<target){
                low = mid+1
            }
            else{
                high = mid-1
            }
        }
        return -1
    }
}