public class DynamicProgramming {
    public int fibonaaci(int n, int[] dp) {
        if (n <= 1) return n;
        if (dp[n] != -1) return dp[n]; 
        dp[n] = fibonaaci(n-1, dp) + fibonaaci(n-2, dp);
        return dp[n];
    }
    public static void main(String[] args) {
        DynamicProgramming fibo = new DynamicProgramming();
        int n = 6;
        int[] dp = new int[n+1];
        int sol = fibo.fibonaaci(n, dp);
        System.out.println(sol);
    }
}
