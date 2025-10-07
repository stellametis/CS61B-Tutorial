/** Class that prints the Collatz sequence starting from a given number.
 *  @author YOUR NAME HERE
 */
public class Collatz {

    /** Buggy implementation of nextNumber! */
    /**用于计算科拉茨序列中当前数字的下一个数字，@param n 当前要计算下一个数字的整数，@return 计算得到的下一个整数*/
    public static int nextNumber(int n) {
        if (n  == 128) {
            return 1;
        } else if (n % 2 == 1) {
            return 3 * n + 1;
        } else {
            return n / 2;
        }
    }
/**主方法，程序的入口*/
    public static void main(String[] args) {
        int n = 5;
        System.out.print(n + " ");
        while (n != 1) {
            n = nextNumber(n);
            System.out.print(n + " ");
        }
        System.out.println();
    }
}

