fun main(){
    val root = Node(1)
    root.left = Node(2)
    root.right = Node(3)

    root.left?.left = Node(4)
    root.right?.left = Node(5)
    root.right?.right = Node(6)

    root.right?.left?.left = Node(7)
    root.right?.left?.right = Node(8)

    println(InorderTreeTraversal.findInorderTraversal(root))
}

class Node(var data: Int) {
    var left: Node? = null
    var right: Node? = null
}

object InorderTreeTraversal{
    fun findInorderTraversal(root: Node): List<Int>{
        val list: MutableList<Int> = mutableListOf()

        inorderHelper(root, list)

        return list
    }

    private fun inorderHelper(root: Node?, list: MutableList<Int>) {
        if(root == null){
            return
        }
        inorderHelper(root.left, list)
        list.add(root.data)
        inorderHelper(root.right, list)

    }
}