fun main(){
    val x = arrayOf(1,3,5,7)
    val y = arrayOf(2,4,6)

    SortedMergeArrays2.merge(x, y).forEach {
        print("$it ")
    }
}

object SortedMergeArrays2{
    fun merge(x: Array<Int>, y: Array<Int>): Array<Int>{
        val arr = mutableListOf<Int>();
        arr.addAll(x)
        arr.addAll(y)

        for (i in 0 until arr.size-1){
            for(j in i+1 until arr.size){
                if(arr.get(i)<arr.get(j)){
                    val temp = arr.get(i)
                    arr.set(i, arr.get(j))
                    arr.set(j, temp)
                }
            }
        }

        return arr.toArray()
    }
}

private fun MutableList<Int>.toArray(): Array<Int> {
    val sortedArray: Array<Int> = Array(this.size){1}

    for (i in 0 until this.size){
        sortedArray.set(i, this.get(i))
    }

    return sortedArray
}
