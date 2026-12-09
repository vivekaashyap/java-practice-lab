
public class _01PrintNo {
    public static void main(String[] args) {
        int n[] = {1, 2, 3, 4};
        int i = 0;
        System.out.print(print(n, i));
    }
    public static boolean print(int[] n, int i) {
        if (n.length - 1 == i) {
            return true;
        }
        if (n[i] > n[i + 1]) {
            return false;
        }
        return print(n, i + 1);
    }
}
