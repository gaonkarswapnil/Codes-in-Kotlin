fun main(){
    val root = Node(1)
    root.left = Node(2)
    root.right = Node(3)

    root.left?.left = Node(4)
    root.right?.left = Node(5)
    root.right?.right = Node(6)

    root.right?.left?.left = Node(7)
    root.right?.left?.right = Node(8)

    PreorderTreeTraversal.findPreorderTraversal(root).forEach {
        print("$it ")
    }
}

object PreorderTreeTraversal{
    fun findPreorderTraversal(root: Node): List<Int>{
        val list: MutableList<Int> = mutableListOf()

        preorderHelper(root, list)

        return list
    }

    private fun preorderHelper(root: Node?, list: MutableList<Int>) {
        if(root==null){
            return
        }
        list.add(root.data)
        preorderHelper(root.left, list)
        preorderHelper(root.right, list)

    }
}