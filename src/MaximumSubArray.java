import java.util.Random;

public class MaximumSubArray {

    public static int mcsOn3(int[] x){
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

    public static int mcsOn2A(int[] x){
        int n = x.length;
        int maxSoFar = 0;

        for(int low = 0; low < n; low++){
            int sum = 0;

            for(int r = low; r < n; r++){
                sum += x[r];

                if(sum > maxSoFar){
                    maxSoFar = sum;
                }
            }
        }
        return maxSoFar;
    }

    public static int mcsOn2B(int[] x){
        int n = x.length;
        int[] sumTo = new int[n];
        sumTo[0] = x[0];


        int maxSoFar = 0;

        for(int i = 1; i < n; i++){
            sumTo[i] = sumTo[i - 1] + x[i];
        }

        for(int low = 0; low <= n; low++){
            for(int high = low; high < n; high++){
               int sum;
               if(low==0){
                   sum = sumTo[high];
               }else{
                   sum = sumTo[high] - sumTo[low - 1];
               }

                if(sum > maxSoFar){
                    maxSoFar = sum;
                }
            }

        }
        return maxSoFar;
    }

    public static int mcsOn(int[] x){
        int n = x.length;
        double maxSoFar = 0.0;
        double maxToHere = 0.0;
        for(int i = 1; i < n; i++){
            maxToHere = Math.max(maxToHere + x[i],0.0);
            maxSoFar = Math.max(maxSoFar, maxToHere);
        }
        return (int) maxSoFar;
    }

    public static void main(String[] args){
        int n = 20;
        Random rand = new Random();
        int[] x = new int[n];
        for(int k = 0; k < n; k++){
            int r = rand.nextInt(n) + 1;
            int p = (int)Math.pow(-1,rand.nextInt(3) + 2);
            x[k] = r * p;
        }
        int countP = 0;
        int countM = 0;

        for(int f : x){
            if(f < 0){
                countM +=1;
            }else{
                countP += 1;
            }
        }
        System.out.println(countM+  " " + countP +  " " + countP+ " " +countM);
        System.out.println(mcsOn3(x) +  " " + mcsOn2A(x)+ " " +mcsOn2B(x) +  " " + mcsOn(x));
        System.out.println(mcsOn3(x) + " " + mcsOn2A(x)+ " " +mcsOn2B(x) +  " " + mcsOn(x));
        System.out.println(mcsOn3(x) + " " + mcsOn2A(x)+ " " +mcsOn2B(x) +  " " + mcsOn(x));
        System.out.println(mcsOn3(x) + " " + mcsOn2A(x)+ " " +mcsOn(x) +  " " + mcsOn(x));

    }
}
