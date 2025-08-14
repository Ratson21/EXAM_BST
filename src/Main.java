//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] data = {20, 17, 12, 14, 27, 9, 23, 20, 21, 27};

        BST bst = new BST();
        for (int num : data) {
            bst.insert(num);
        }

        System.out.print("InOrder   : ");
        bst.inorder(bst.root);
        System.out.println();

        System.out.print("PreOrder  : ");
        bst.preorder(bst.root);
        System.out.println();

        System.out.print("PostOrder : ");
        bst.postorder(bst.root);
        System.out.println();
    }
}