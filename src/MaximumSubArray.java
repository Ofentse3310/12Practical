public class MaximumSubArray {

    private static int mcsOn3(int[] x){
        int n = x.length;
        int maxSoFar = 0;

        for(int low = 0; low < n; low++){

            for(int high = low; high < n; high++){
                int sum = 0;

                for(int r = high; r <= high; r++){
                    sum += x[r];

                    if(sum > maxSoFar){
                        maxSoFar = sum;
                    }
                }
            }
        }
        return maxSoFar;
    }

    private static int mcsOn2A(int[] y){
        int n = y.length;
        int maxSoFar = 0;

        for(int low = 0; low < n; low++){
            int sum = 0;

            for(int r = low; r < n; r++){
                sum += y[r];

                if(sum > maxSoFar){
                    maxSoFar = sum;
                }
            }
        }
        return maxSoFar;
    }

    private static int mcsOn2B(int[] z){
        int n = z.length;
        int[] sumTo = new int[0];

        for(int i = 0; i < n; i++){
            sumTo[i] = sumTo[i - 1] + z[i];
        }int maxSoFar = 0;
        for(int low = 0; low <= n; low++){
            for(int high = low; high < n; high++){
                int sum = sumTo[high] - sumTo[low - 1];

                if(sum > maxSoFar){
                    maxSoFar = sum;
                }
            }

        }
        return maxSoFar;
    }

    private static int mcsOn(int[] w){
        int n = w.length;
        double maxSoFar = 0.0;
        double maxToHere = 0.0;
        for(int i = 1; i < n; i++){
            maxToHere = Math.max(maxToHere + w[i],0.0);
            maxSoFar = Math.max(maxSoFar, maxToHere);
        }
        return (int) maxSoFar;
    }

    public static void main(String[] args){
        int[] arr = {-2, 3, -1, 5, -6};
        System.out.println("Maximum subarray sum: "+ maxN3(arr));
    }
}
