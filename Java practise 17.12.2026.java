import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();
        int[] a = new int [s];
        int max = 0, sum = 0;
        for (int i = 0; i < s; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < s; i++) {
            if(a[i] > max){
                max = a[i];}
            sum = sum + a[i];

    }
        System.out.println(java.util.Arrays.toString(a));
        System.out.println(sum);
        System.out.println(max);
}
}
