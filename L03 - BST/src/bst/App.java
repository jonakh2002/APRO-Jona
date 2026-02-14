package bst;

import java.util.List;

public class App {
    public static void main(String[] args) {

        BST<Integer> bst = new BST<>();
        bst.insert(45);
        bst.insert(77);
        bst.insert(22);
        bst.insert(11);
        bst.insert(30);
        bst.insert(90);
        bst.insert(15);
        bst.insert(25);
        bst.insert(88);

        //bst.inorder();
        //bst.postorder();
        //bst.preorder();

        List<Integer> list = bst.inOrderList();
        System.out.println(list);
        System.out.println(bst.height());
        System.out.println(bst.max());
        System.out.println(bst.min());
        System.out.println(bst.leafCount());
        System.out.println(bst.sum());

    }
}
