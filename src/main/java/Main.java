public class Main {
//    public static int sum(int a, int b){
//        return a+b;
//    }
//    public static float sum(float a, float b){
//        return a+b;
//    }
//   public static double sum(double a, double b){
//        return a+b;
//   }
//   public static <T extends Number> double sum(T a, T b){
//        return a.doubleValue()+b.doubleValue();
//   }

  //  public static void main(String[] args) {
        //double sum = sum((double)1.0, (double)2.0);
        //float sum2 = sum((float) 1.0, (float) 2.0);
//        float sum = (float)sum (1.2,5.6);
//        System.out.println("sum = " + sum);
//    }
//    public static int sum(int a, int b){
//        return a+b;
//    }
//    public static float sum1(float a, float b){
//        return a+b;
//    }
    public static <T extends Number> double sum(T a, T b){
        return a.doubleValue()+b.doubleValue();
    }

    public static void main(String[] args) {

       // float result = (float) sum(1,2.2);
        System.out.println(sum(1,3));
        System.out.println(sum(1,2));

      //  System.out.println(result);

    }

}
