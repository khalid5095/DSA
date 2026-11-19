package DataStructure;
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data=data;
    }

}
public class TreeImplementation {
    Node root;
    void insert(int data){
       root=insertRec(root,data);
    }

    private Node insertRec(Node root, int data) {
        if (root==null){
            root=new Node(data);
        } else if (data< root.data) {
            root.left=insertRec(root.left,data);
        } else if (data>root.data) {
            root.right=insertRec(root.right, data);
        }
        return root;
    }
    void inOrder(){
        inOrderRec(root);
        }

    private void inOrderRec(Node root) {
        if (root != null){
            inOrderRec(root.left);
            System.out.print(root.data+"\t");
            inOrderRec(root.right);
        }
    }
}
