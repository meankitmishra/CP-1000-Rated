//package org.example;

import java.util.Scanner;

public class NotAdjacentMatrix {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt();
            if(n==1){
                System.out.println(1);
                continue;
            }
            if(n==2){
                System.out.println(-1);
                continue;
            }
            int numOdd = (n*n) /2;
            if((n*n)%2!=0){
                numOdd++;
            }
            int numEven = (n*n) - numOdd;
            int odd = 1;
            int even = 2;
            for(int i=0; i<n; i++){
                for(int j=0; j<n; j++){
                    if(numOdd>0){
                        System.out.print(odd+" ");
                        odd+=2;
                        numOdd--;

                    }else{
                        System.out.print(even+" ");
                        even+=2;
                    }
                }
                System.out.println();
            }

        }
    }
}
