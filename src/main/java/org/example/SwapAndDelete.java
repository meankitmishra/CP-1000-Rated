package org.example;

//https://codeforces.com/problemset/problem/1913/B
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class SwapAndDelete {
    public static void main(String[] args) {
        FastReader in = new FastReader();
        StringBuilder out = new StringBuilder();
        int t = in.nextInt();
        while (t-- > 0) {
            String s = in.next();
            int n = s.length();
            int count1 = 0;
            int count0 = 0;
            for(int i = 0; i < n; i++){
                if(s.charAt(i) == '1'){
                    count1++;
                }else{
                    count0++;
                }
            }
            if(count1 == count0){
                out.append("0\n");
//                System.out.println(0);
                continue;
            }
            StringBuilder stringBuilder = new StringBuilder();
            int ans = 0;
            for(int i = 0; i < n; i++){
                if(count0>0 && s.charAt(i) == '1' ){
                    stringBuilder.append("0");
                    count0--;
                    ans++;
                }else if (count1>0 && s.charAt(i) == '0'){
                    stringBuilder.append('1');
                    count1--;
                    ans++;
                }else{
                    break;
                }
            }

            int ops = s.length() - ans;
            out.append(ops+"\n");
        }
        System.out.println(out);
//        out.delete(0, out.length());

    }


    // fast i-o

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
