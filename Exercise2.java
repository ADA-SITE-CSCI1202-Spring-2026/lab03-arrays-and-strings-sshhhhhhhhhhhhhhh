import java.util.Scanner;

public class Exercise2{
    public static int findMax(int[] a){
        int mx = Integer.MIN_VALUE;
        for(int cur : a){
            mx = Math.max(cur, mx);
        }
        return mx;
    }
    public static int findMin(int[] a){
        int mn = Integer.MAX_VALUE;
        for(int cur : a){
            mn = Math.min(mn, cur);
        }
        return mn;
    }

    public static int[] findMinMax(int[] a){
        int mn = Integer.MAX_VALUE;
        int mx = Integer.MIN_VALUE;
        for(int cur : a){
            mn = Math.min(mn, cur);
            mx = Math.max(mx, cur);
        }
        int[] res = new int[2];
        res[0] = mn;
        res[1] = mx;
        return res;
    }

    public static void main(String[] args){
        if (args.length > 0) {
            int[] a = new int[args.length];
            for (int i = 0; i < args.length; i++) {
                a[i] = Integer.parseInt(args[i]);
            }
            System.out.println("input:");
            System.out.println("Min = " + findMin(a));
            System.out.println("Max = " + findMax(a));

            int[] both = findMinMax(a);
            System.out.println("Min and Max together = " + both[0] + ", " + both[1]);
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a2 = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a2[i] = sc.nextInt();
        }
        System.out.println("Scanner input:");
        System.out.println("Min = " + findMin(a2));
        System.out.println("Max = " + findMax(a2));

        int[] both2 = findMinMax(a2);
        System.out.println("Min and Max together = " + both2[0] + ", " + both2[1]);

        sc.close();
    }
}




