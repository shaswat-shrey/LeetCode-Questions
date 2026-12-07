public class NxtWave {
    public int binaryMistry(int n, String s) {
        int len = s.length()-1;
        if (s.charAt(0) == '0' && s.charAt(len) == '0') {
            return len+1;
        }
        if (s.charAt(0) == '1' && s.charAt(len) == '1') {
            return len+1;
        }
        int i = 0;
        int j = len;
        int count = 0;
        while (i <= j) {
            if (i == j) return 1;
            if (s.charAt(0) == '0' && s.charAt(len) == '1') {
                i++; 
                j--;
            }else if (s.charAt(0) == '1' && s.charAt(len) == '0') {
                i++;
                j--;
            }else {
                break;
            }
        }
        if (i > j) return count;
        while (i <= j) {
            count++;
            i++;
        }
        return count;
    }
    public static void main(String[] args) {
        int number = 6;
        NxtWave obj = new NxtWave();
        String str = "011010";
        int result = obj.binaryMistry(number, str);
        System.out.println(result);
    }
}

/* 
Python 
Java 
JavaScript/ypeScript 
Swift 
Rust 
C/C++ 
Go
SQL
*/