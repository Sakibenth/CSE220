//Assignment Task (must Submit)
// Complete the isBST method
public class Task6 {

    //===================================TASK#6======================
    // This method takes only one parameter
    // it is root of the given tree
    // You can use extra helper private static methods as per need
    public static Boolean isBST( BSTNode root ){
        if(root==null){
            return true;
        }
        if(root.left==null && root.right==null){
            return true;
        }
       int leftmax=leftMax(root.left);
       int rightmin=rightMin(root.right);

       if(leftmax<=root.elem && rightmin>=root.elem){
           return true;
       }
       else{
           return false;
       }
    }
    private static int leftMax(BSTNode root){
        if(root==null){
            return -999999;
        }
        int left=leftMax(root.left);
        int right=leftMax(root.right);
        return Math.max(root.elem,Math.max(left,right));
    }
    private static int rightMin(BSTNode root) {
        if (root == null) {
            return 999999;
        }
        int left = rightMin(root.left);
        int right = rightMin(root.right);
        return Math.min(root.elem, Math.min(left, right));
    }
}
