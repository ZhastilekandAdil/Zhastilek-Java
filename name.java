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
            for (int i = 0 ; i < s-1; i++){
                for(int j = 0; j < s-1-i; j++){
                    if(a[j]>a[j+1]){
                        int temp=a[j];
                        a[j]= a[j+1];
                        a[j+1]=temp;
                    }
                }
            }
            int even=0;
            for (int i = 0; i < s; i++) {
                if (a[i]%2==0);{;
                    even++;
                }
            }

            System.out.println(java.util.Arrays.toString(a));
            System.out.println(sum);
            System.out.println(max);
            System.out.println(a[a.length-2]);
            System.out.println(even);
    }
    }
