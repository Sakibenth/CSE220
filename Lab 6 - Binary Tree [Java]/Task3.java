//LAB TASK NO NEED TO SUBMIT
// Complete the sumTree method
public class Task3 {
        public static Integer sumTree( BTNode root ){
              return helper(root,0);
        }
         public static Integer helper(BTNode root,int lvl){
            if(root==null){
                return 0;
            }
            if(lvl==0){
                return (int)root.elem+helper(root.left,lvl+1)+helper(root.right,lvl+1);
            }
            return ((int)root.elem%lvl)+helper(root.left,lvl+1)+helper(root.right,lvl+1);
        }
}
