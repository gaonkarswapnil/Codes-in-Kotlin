fun main(){
    val nums: Array<Int> = arrayOf(2, 1, 3, 5, 4, 7, 6, 8, 9)
    print(SearchNearlySortedArray.findIndex(nums, 5))
}

object SearchNearlySortedArray{
    fun findIndex(nums: Array<Int>,target: Int): Int{
        for (i in 0 until nums.size){
            if(target==nums.get(i)){
                return i
            }
        }

        return -1
    }
}