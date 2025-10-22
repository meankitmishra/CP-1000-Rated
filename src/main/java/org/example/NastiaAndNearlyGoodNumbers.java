//package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class NastiaAndNearlyGoodNumbers {
    public static void main(String[] args) {
        FastReader in = new FastReader();
        int t = in.nextInt();
        while(t-->0){
            int a = in.nextInt();
            int b = in.nextInt();
//            if(a==b){
//                System.out.println("NO");
//                continue;
//            }
//            if(a==1||b==1){
//                System.out.println("NO");
//                continue;
//            }
//            if(a%b == 0){
//                System.out.println("NO");
//                continue;
//            }
            if(b ==1 ){
                System.out.println("No");
                continue;
            }
            long z = (long)a*(long)b*(long)3;
            long x = (long)a*((long)(b*3)-1);
            long y = z-x;
            System.out.println("YES");
            System.out.println(x + " " +  y + " " +z);
        }
    }
    static class FastReader{
        BufferedReader br;
        StringTokenizer st;

        public FastReader(){
            this.br = new BufferedReader(new InputStreamReader(System.in));
        }

        //
        String next(){
            while(st == null || !st.hasMoreElements()){
                try{
                    st = new StringTokenizer(br.readLine());
                }catch(IOException e){
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int  nextInt(){
            return Integer.parseInt(next());
        }

        long nextLong(){
            return Long.parseLong(next());
        }

        double nextDouble(){
            return Double.parseDouble(next());
        }

        String nextLine(){
            String str = "";
            try {
                if (st.hasMoreTokens()) {
                    str = st.nextToken("\n");
                } else {
                    str = br.readLine();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            return str;
        }

        int[]  nextIntArr(int n){
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {

                arr[i] = nextInt();
            }
            return arr;
        }

    }
}
