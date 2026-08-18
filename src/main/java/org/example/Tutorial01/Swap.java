package org.example.Tutorial01;

public class Swap {
    void SwapUsingTemp(int x,int y){
        int temp=x;
        x=y;
        y=temp;
        System.out.println("After swap using temp:\nx="+x+" and y="+y);
    }
    void SwapWithoutTemp(int x,int y){
        x=x+y;
        y=x-y;
        x=x-y;
        System.out.println("\nAfter swap without using temp:\nx="+x+" and y="+y);
    }
    public void main(String[] args){
        /*Assuming roll_no1 is 13 and roll_no2 is 14 in
        the attendance register, and we need to swap them. */
        //Swapping using temp:
        SwapUsingTemp(13,14);
        //Swapping without using temp:
        SwapWithoutTemp(13,14);
    }
}
