package DataStructure;

public class TreeMain {
    public static void main(String[] args) {
        TreeImplementation tree=new TreeImplementation();
        tree.insert(2);
        tree.insert(15);
        tree.insert(5);
        tree.insert(7);
        tree.insert(8);
        tree.insert(12);
        tree.inOrder();
    }
}
