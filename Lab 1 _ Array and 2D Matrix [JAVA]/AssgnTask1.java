//Assignment Task 01: Container with Most Water
class AssgnTask1{

    //Complete this method so that it gives the Expected Output
    //YOU ONLY HAVE TO SUBMIT THIS METHOD, NO OTHER DRIVER CODE
    public static void mostWater( Integer[] height ){
      int area=-1;
      for(int i=0;i<height.length-1;i++){
        for(int j=i+1;j<height.length;j++){
          int l=j-i;
          int h=0;
          if(height[i]<height[j]){
            h=height[i];
          }
          else{
            h=height[j];
        }
        if(l*h>area){
            area=l*h;
        }
      }
    }
       System.out.println(area);
}

    //DO NOT CHANGE ANY DRIVER CODE BELOW THIS LINE
    public static void main(String[] args){
        Integer[] array = {1,8,6,2,5,4,8,3,7};
        System.out.println("Given Array: ");
        Arr.print(array);
        System.out.println("\nExpected Output:");
        System.out.print("49");
	System.out.print("\nYour Output:\n");
        mostWater( array );

    }
}
