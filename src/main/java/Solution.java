public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/


    public Solution() {}


    public String everyOtherChar(String str) {
    int length = str.length();
    String x=" ";
    String everyOtherChar = "";
    for (int i=0; i<length; i+=2) {


         everyOtherChar += (str.charAt(i));
 
x = String.valueOf(everyOtherChar);


    }




return x;


}
   


    public int halvingSteps(int num) {
    int x=0;
        while (num > 1);
 
    num/=2;


    x+=1;


        return x;
    }


    public double factorial(int num) {
    double factorial=0;


   for ( double x=0; x<=num; x++) {


    for (double y=num; y <= 1; y--) {


    factorial = x * y;
        }
   }
     
   
              return factorial;
   


    }


    public String rightTriangle(int rows, String symbol) {


 String triangle=" ";


   for ( int x=0; x<=rows; x++) {


System.out.println(triangle + symbol);


    for (int y=0; y<=x; y++) {


          System.out.println(triangle + symbol);


        }


        }
     
   
              return triangle;
   


    }
}
