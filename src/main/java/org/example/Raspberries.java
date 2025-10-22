//package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class Raspberries {
    public static void main(String[] args) {
        FastReader in = new FastReader();
        StringBuilder out = new StringBuilder();
        HashMap<Integer,Integer> factor2 = new HashMap<>();
        factor2.put(2,1);
        HashMap<Integer,Integer> factor3 = new HashMap<>();
        factor3.put(3,1);
        HashMap<Integer,Integer> factor4 = new HashMap<>();
        factor4.put(2,2);
        HashMap<Integer,Integer> factor5 = new HashMap<>();
        factor5.put(5,1);
        HashMap<Integer,Integer> factor6 = new HashMap<>();
        factor6.put(2,1);
        factor6.put(3,1);
        HashMap<Integer,Integer> factor7 = new HashMap<>();
        factor7.put(7,1);
        HashMap<Integer,Integer> factor8 = new HashMap<>();
        factor8.put(2,3);
        HashMap<Integer,Integer> factor9 = new HashMap<>();
        factor9.put(3,2);
        HashMap<Integer,Integer> factor10 = new HashMap<>();
        factor10.put(5,1);
        factor10.put(2,1);
        HashMap<Integer,Integer>[] factors = new HashMap[11];

        factors[0] = new HashMap<>();
        factors[1] = new HashMap<>();
        factors[2] = factor2;
        factors[3] = factor3;
        factors[4] = factor4;
        factors[5] = factor5;
        factors[6] = factor6;
        factors[7] = factor7;
        factors[8] = factor8;
        factors[9] = factor9;
        factors[10] = factor10;

        int t = in.nextInt();
        while(t-- > 0){
            int n = in.nextInt();
            int k = in.nextInt();
            int[] a = new int[n];
            HashMap<Integer,Integer> curr = new HashMap<>();
            int min = Integer.MAX_VALUE;
            for(int i = 0; i < n; i++){
                a[i] = in.nextInt();
                if(a[i]%k!=0){
                    min = Math.min(min,k - (a[i]%k));
                }else{
                    min = 0;
                }
                if(k == 4){
                    for(int b : factors[a[i]].keySet()){
                        curr.put(b,curr.getOrDefault(b,0)+1);
                    }
                }
            }
            if( k == 4){
                for(int i : factors[k].keySet()){
//                    System.out.println(i);
                    if(curr.containsKey(i)){
//                        System.out.println( curr.get(i) + " " + factors[k].get(i));
                        min = Math.min(min, factors[k].get(i) - curr.get(i));
                    }else{
//                        System.out.println(curr.get(i) + " " + factors[k].get(i));
                        min = Math.min(min, factors[k].get(i));
                    }
                }
            }

            min = Math.max(0,min);
            if(k == 4 && min >2){
                min = 2;
            }
            out.append(min);
            out.append("\n");
        }
        System.out.println(out.toString());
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
