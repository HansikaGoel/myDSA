package StringMatching;

public class StringMatchingBrute {
    public static void main(String[] args) {
        char[] arr = {'a','b','a','b','c','a','b','c','d'};
        char[] pattern = {'a','b','c','d'};
        int k = 0;
        for (int i = 0; i < arr.length; i++) {
            if (pattern[0] == arr[i]) {
                int j = i;
                k = 0;

                while (k < pattern.length && arr[j] == pattern[k]) {
                    k++;
                    j++;
                }
                if (k == pattern.length) {
                    break;
                }
            }
        }
        System.out.println(k == pattern.length ? "YES" : "NO");
    }
}