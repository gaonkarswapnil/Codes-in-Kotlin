fun main(){
    val root = Node(1)
    root.left = Node(2)
    root.right = Node(3)

    root.left?.left = Node(4)
    root.right?.left = Node(5)
    root.right?.right = Node(6)

    root.right?.left?.left = Node(7)
    root.right?.left?.right = Node(8)

    PostorderTreeTraversal.findPostorderTraversal(root).forEach {
        print("$it ")
    }
}

object PostorderTreeTraversal{
    fun findPostorderTraversal(root: Node): List<Int>{
        val list: MutableList<Int> = mutableListOf()

        postorderHelper(root, list)

        return list
    }

    private fun postorderHelper(root: Node?, list: MutableList<Int>) {
        if(root==null){
            return
        }
        postorderHelper(root.left, list)
        postorderHelper(root.right, list)
        list.add(root.data)
    }
}