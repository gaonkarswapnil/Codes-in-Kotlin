fun main(){
    val nums: Array<Int> = arrayOf(0, 0, 1, 1, 1, 1, 1)
    print(CountOnes.countOnes(nums))
}

object CountOnes{
    fun countOnes(nums: Array<Int>): Int{
        var count = 0;

        for (i in nums){
            if(i==1){
                count++
            }
        }

        return  count
    }
}