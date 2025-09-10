fun main(){
    val list: MutableList<Int> = mutableListOf(5, 4, 6, -1, 3)
    RearrangeArray2.rearrange(list).forEach {
        print("$it ")
    }
}

object RearrangeArray2{
    fun rearrange(list: MutableList<Int>): List<Int> {
        val positive: MutableList<Int> = mutableListOf()
        val negative: MutableList<Int> = mutableListOf()
        for(i in list){
            if (i>=0){
                positive.add(i)
            }else{
                negative.add(i)
            }
        }
        list.removeAll(list)

        val positiveSize = positive.size
        val negativeSize = negative.size
        var index = 0;

        while (index < positiveSize || index < negativeSize){
            if(index < positiveSize){
                list.add(positive.get(index))
            }
            if(index<negativeSize){
                list.add(negative.get(index))
            }
            index++;
        }
        return list
    }
}