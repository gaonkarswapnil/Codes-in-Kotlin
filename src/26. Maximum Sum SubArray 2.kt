fun main() {
    val list: List<Int> = listOf(-2, 2, -1, 2, 1, 6, -10, 6, 4, -8)
    println(MaximumSumSubArray2.findMaxSumSubarray(list))
}

object MaximumSumSubArray2{
    fun findMaxSumSubarray(list: List<Int>): List<Int>{
        val maxList: MutableList<Int> = mutableListOf()
        val tempList: MutableList<Int> = mutableListOf()
        val n = list.size
        var sum = 0;
        var max = Int.MIN_VALUE

        for(i in 0 until n){
            for(j in i until n){
                sum = 0
                tempList.removeAll(tempList)
                for(k in i..j){
                    sum += list.get(k)
                    tempList.add(list.get(k))
                }
                if(max<=sum){
                    max = sum
                    maxList.removeAll(maxList)
                    maxList.addAll(tempList)
                }
            }
        }
        return maxList
    }
}