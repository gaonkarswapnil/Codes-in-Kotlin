fun main(){
    val nums = arrayOf(9, -3, 5, -2, -8, -6, 1, 3)
    RearrangeArray.rearrange(nums)
}

object RearrangeArray {
    fun rearrange(nums: Array<Int>) {
        var pointer = 0
        for (i in 0 until nums.size-1){
            if(nums.get(pointer)>0){
                for (j in i+1 until nums.size){
                    if(nums.get(j)<0){
                        val temp = nums.get(pointer)
                        nums.set(pointer, nums.get(j))
                        nums.set(j, temp)
                        break;
                    }
                }
            }
            pointer++;
        }

        nums.forEach {
            println(it)
        }
//        println(pointer)
    }
}