fun main(){
    val arr: Array<Int> = arrayOf(1, 3, 4, 2, 0)
    RearrangeArray3.rearrange(arr).forEach {
        print("$it ")
    }
}

object RearrangeArray3{
    fun rearrange(arr: Array<Int>): Array<Int>{
        val length = arr.size

        for (i in 0 until arr.size){
            arr[arr[i]%length] += i*length
        }

        for (i in 0 until arr.size){
            arr[i] = arr[i]/length
        }

        return arr
    }
}