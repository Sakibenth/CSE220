//Assignment Task 03: Matrix Compression
class AssgnTask3{

    //Complete this method so that it gives the Expected Output
    //YOU ONLY HAVE TO SUBMIT THIS METHOD, NO OTHER DRIVER CODE
    // TO DO
    public static Integer[][] compressMatrix( Integer[][] matrix ){
        int row=matrix.length;
        int col=matrix[0].length;
        Integer[][] compressed=new Integer[row/2][col/2];
        int j=0;
        int k=0;
        while(j<col){
            int h=0, i=0;
            while(i<row){
                int elem=matrix[i][j]+matrix[i][j+1]+matrix[i+1][j]+matrix[i+1][j+1];
                compressed[h][k]=elem;
                h++;
                i+=2;
            }
            k++;
            j+=2;
        }
        //For this task you'll need to create new 2D array
        //remove the line below and return the newly created Compressed 2D matrix
        return compressed;
    }

    //DO NOT CHANGE ANY DRIVER CODE BELOW THIS LINE
    public static void main(String[] args){
        Integer[][] matrix = {
            { 1 , 2 , 3 , 4 },
            { 5 , 6 , 7 , 8 },
            { 1 , 3 , 5 , 2 },
            {-2 , 0 , 6 ,-3 }
        };
        System.out.println("Given Matrix: ");
        Arr.print2D(matrix);
        
        System.out.println("\nExpected Output:");
        System.out.print("| 14 | 22 |\n| 2  | 10 |\n");
        
        System.out.print("\nYour Output:\n");
        Integer[][] returnedArray = compressMatrix( matrix );
        Arr.print2D( returnedArray );
    }
}