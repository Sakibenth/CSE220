public class AssignmentTask7 {

    //SUBMIT ONLY THIS METHOD
    public static void rangeMove(DNode dh, int start, int end) {
        DNode prev=dh;
        DNode temp=dh.next;
        DNode last=dh;
        while(last.next!=dh){
            last=last.next;
        }
        for(int i=0;i<size(dh);i++){
         if((int)temp.elem>= start && (int)temp.elem<=end){
            prev.next=temp.next;
            if(temp.next!=null){
                temp.next.prev=prev;
            }
            last.next=temp;
            temp.prev=last;
            temp=temp.next;
            last=last.next;
            last.next=dh;
            dh.prev=last;
         }
         else{
            prev=prev.next;
            temp=temp.next;
          }
        }
    }
    public static int size(DNode dh){
        DNode temp=dh.next;
        int size=1;
        while(temp!=dh){
            size++;
            temp=temp.next;
        }
        return size;
    }

    //DO NOT SUBMIT THE DRIVER CODE BELOW
    //SUBMITTING IT WILL INCREASE YOUR PLAG % FOR NO REASON
    public static void main(String[] args) {
        Object[] values = {5, 3, 7, 1, 9, 6, 2, 4};
        DNode dh = LinkedListHelpers.createDummyHeadedDoublyLL(values, true);

        System.out.println("Given Linked List:");
        LinkedListHelpers.printDummyHeadedDoublyCircularLL(dh);

        System.out.println("\nExpected Output:");
        Object[] expected = {3, 1, 9, 2, 4, 5, 7, 6};
        DNode expectedHead = LinkedListHelpers.createDummyHeadedDoublyLL(expected, true);
        LinkedListHelpers.printDummyHeadedDoublyCircularLL(expectedHead);
        
        //Running the Range Move with [5,7] range 
        rangeMove(dh, 5, 7);
        //Printing after Range Move
        System.out.println("\nYour Output:");
        LinkedListHelpers.printDummyHeadedDoublyCircularLL(dh);
    }
}
