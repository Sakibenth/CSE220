//LAB TASK NO NEED TO SUBMIT
// Complete the smallestLevel method
public class Task2 {
    public static void smallestLevel( BTNode root, Integer[] levelArray, int lvl ){
        populate(levelArray);
        helper(root,levelArray,0);
    }
    public static void helper(BTNode root,Integer[] arr,int lvl ) {
        if(root==null){
            return;
        }
        helper(root.left,arr,lvl+1);
        helper(root.right,arr,lvl+1);
        if((int)root.elem<(int)arr[lvl]){
            arr[lvl]=(Integer)root.elem;
        }
    }
    public static Integer[] populate (Integer[] arr){
        for(int i=0;i<arr.length;i++){
            arr[i]=Integer.MAX_VALUE;
        }
        return arr;
    }
}
