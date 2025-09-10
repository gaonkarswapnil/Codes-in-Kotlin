fun main(){
    val nums: Array<Int> = arrayOf(1, 3, 1, 1)
    println(MajorityElement.findMajority(nums))
}

object MajorityElement{
    fun findMajority(nums: Array<Int>): Int{
        val half: Int = nums.size/2
        val map: MutableMap<Int, Int> = mutableMapOf();

        for(i in nums){
            map[i] = map.getOrDefault(i, 0)+1
        }

        for (i in map.keys){
            if(map.get(i)!! > half){
                return i;
            }
        }

        return 0;
    }
}