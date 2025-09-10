fun main(){
    val x = Node(1)
    x.left = Node(2)
    x.right = Node(3)
    x.left?.left = Node(4)
    x.right?.left = Node(5)
    x.right?.right = Node(6)
    x.right?.left?.left = Node(7)
    x.right?.left?.right = Node(8)

    val y = Node(1)
    y.left = Node(2)
    y.right = Node(3)
    y.left?.left = Node(4)
    y.right?.left = Node(5)
    y.right?.right = Node(6)
    y.right?.left?.left = Node(7)
    y.right?.left?.right = Node(8)

    CheckIdenticalBinaryTrees.isIdentical(x,y).also {
        println(it)
    }
}

object CheckIdenticalBinaryTrees{
    fun isIdentical(x: Node?, y: Node?): Boolean{
        if(x==null && y==null){
            return true
        }

        if(x==null || y==null){
            return false
        }

        if(x.data!=y.data){
            return false
        }

        return isIdentical(x.left, y.left) && isIdentical(x.right, y.right)
    }
}