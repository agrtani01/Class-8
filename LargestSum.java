import java.util.Scanner; 

class LargestSum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i<n; i++){
            a[i] = sc.nextInt();
        }

        System.out.println("The largest sum of two elements in the array is: " + largestSum(a));
    }

    

    static int largestSum(int[] a){
        int size = a.length;
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;

        for (int i = 0; i<size; i++){

            max2 = max2 + a[i];

            if (max1 < max2){
                max1 = max2;
            }

            if (max2 < 0){
                max2 = 0;
            }

            return max1;
        }
    }
}
}