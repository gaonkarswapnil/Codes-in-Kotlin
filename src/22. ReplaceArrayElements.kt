fun main(){
    val nums: Array<Int> = arrayOf(1, 2, 3, 4, 5)
    ReplaceArrayElements.rearraange(nums)
}

object ReplaceArrayElements{
    fun rearraange(nums: Array<Int>){
        val arr = Array(nums.size){1}
        for(m in 0 until nums.size){
            var prod = 1;
            for (n in 0 until nums.size){
                if(m==n){
                    continue
                }else{
                    prod *= nums[n]
                }
            }
            arr[m]= prod
        }

        println(arr.joinToString())
    }
}