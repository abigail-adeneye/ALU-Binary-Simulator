/**
* Methods for converting between binary and decimal.
*
* @author YOUR NAME
*/
public class Binary {

    /** Constant defines the maximum length of binary numbers. */
    private static final int MAX_LENGTH = 32;

    /**
    * Converts a two's complement binary nubmer to signed decimal.
    *
    * @param b The two's complement binary number
    * @return The equivalent decimal value
    * @exception IllegalArgumentException Parameter array length is longer than MAX_LENGTH.
    */
    public static long binToSDec(boolean[] b) {
        // PROGRAM 1: Student must complete this method
        // Return value is a placeholder.
        // Student should replace with correct return.
        

        // Example of throwing an IllegalArgumentException
        // Student must write code for the required exceptions in other methods.
        // If the exception condition is true, throw the exception
        if(b.length > MAX_LENGTH) {
            throw new IllegalArgumentException(
                "parameter array is longer than " + MAX_LENGTH 
                + " bits. Length is: " + b.length);
        }
        
        // If the method execution reaches this point, the exception was
        // not thrown.
        long decimal = 0;
        
        //Convert binary to unsigned decimal, ignoring the most significant bit (MSB)
         for (int i=b.length-2; i>= 0; i--) {
            if (b[i]) {
                decimal += Math.pow(2,i);
                
            }
        }
        // check if the MSB is negative
        //If the MSB is 1(true), it's a negative number in two's complement form
        if (b[b.length - 1]){
            decimal -= Math.pow(2,b.length - 1);
            
        }


        return decimal;

    } // end binToSDec method

    /**
    * Converts an unsigned binary nubmer to unsigned decimal.
    *
    * @param b The unsigned binary number
    * @return The equivalent decimal value
    * @exception IllegalArgumentException Parameter array length is longer than MAX_LENGTH.
    */
    public static long binToUDec(boolean[] b) {
      
        // PROGRAM 1: Student must complete this method
        // Return value is a placeholder.
        // Student should replace with correct return.
        if(b.length > MAX_LENGTH) {
            throw new IllegalArgumentException(
                "parameter array is longer than " + MAX_LENGTH 
                + " bits. Length is: " + b.length);
        }
        
        // If the method execution reaches this point, the exception was
        // not thrown.
        // Write the rest of the method here.

        long decimal = 0;
        
        // Traverse the binary array and convert it to decimal
        for (int i=b.length-1; i>= 0; i--) {
            if (b[i]) {
                decimal += Math.pow(2,i);
            }
        }
        
        


        return decimal;

    } // end binToUDec method

    /**
    * Converts a signed decimal nubmer to two's complement binary.
    *
    * @param d The decimal value
    * @param bits The number of bits to use for the binary number.
    * @return The equivalent two's complement binary representation.
    * @exception IllegalArgumentException Parameter is outside valid range that can be represented with the given number of bits or is larger than MAX_LENGTH.
    */
    public static boolean[] sDecToBin(long d, int bits) {

        // PROGRAM 1: Student must complete this method
        // Return value is a placeholder.
        // Student should replace with correct return.
        if(bits > MAX_LENGTH || bits < 1) {
            throw new IllegalArgumentException(
                "parameter array is longer than " + MAX_LENGTH 
                + " bits. Length is: " + bits);
        }
        // Check if the decimal value is within the range that can be represented with the given number of bits
        long minValue = -(long) Math.pow(2, bits - 1); // Minimum value for signed integers
        long maxValue = (long) Math.pow(2, bits - 1) - 1; // Maximum value for signed integers

        if (d < minValue || d > maxValue) {
            throw new IllegalArgumentException("The decimal value cannot be represented with " + bits + " bits.");
        }
        // If the method execution reaches this point, the exception was
        // not thrown.

        //call method to convert the |decimal| value to binary
        boolean[] binary = uDecToBin(Math.abs(d),bits);

        
        
            
        //if the decimal is negative, convert the binary array to negative
          if(d < 0)    {
            Boolean foundOne = false;

          // starting from the least significant bits(left side), find the first '1' then swap the rest
              for (int i= 0; i < binary.length; i++) {
                  if (binary[i]){
                      foundOne = true;
                  }
                   if ( foundOne  && i < binary.length-1) {
                      binary[i+1] = !binary[i+1];
                        
                  }
              }                           
          }


        return binary;

    } // end sDecToBin method

    /**
    * Converts an unsigned decimal nubmer to binary.
    *
    * @param d The decimal value
    * @param bits The number of bits to use for the binary number.
    * @return The equivalent binary representation.
    * @exception IllegalArgumentException Parameter is outside valid range that can be represented with the given number of bits or is larger than MAX_LENGTH.
    */
    public static boolean[] uDecToBin(long d, int bits) {

        // PROGRAM 1: Student must complete this method
        // Return value is a placeholder.
        // Student should replace with correct return.

        if(bits > MAX_LENGTH || d >= (1L << bits)) {
            throw new IllegalArgumentException(
                "parameter array is longer than " + MAX_LENGTH 
                + " bits. Length is: " + bits);
        }
        
        // If the method execution reaches this point, the exception was
        // not thrown.

        boolean[] binary = new boolean[bits];


        //convert the decimal value to binary
        long remainder;
        long value = Math.abs(d);
        //loop through the array
        for (int i= 0 ; i < bits ; i++) {
            remainder = value % 2 ;
            value = value/2;
            // check if the reminder is == 1. if it is then b[i] is true
            binary[i] = (remainder == 1);
            
        }
        

        return binary;


        
        
    } // end uDecToBin method

    /**
    * Returns a string representation of the binary number. Uses an
    * underscore to separate each group of 4 bits.
    *
    * @param b The binary number
    * @return The string representation of the binary number.
    */
    public static String toString(boolean[] b) {

        // PROGRAM 1: Student must complete this method
        // Return value is a placeholder.
        // Student should replace with correct return.
    
        StringBuilder sb = new StringBuilder();
        int count = 0;
        // Traverse through the array and build the string representation of the binary number
        for (int i = 0; i < b.length; i++) {
            if (b[i]) {
                sb.append('1' );
            }else {
            sb.append('0');
            }
            count += 1;

            // Add an underscore every 4 bits (except at the end)
            if ((count) % 4 == 0 && i != b.length - 1) {
                sb.append('_');
            }
            
        }
        //reverse the string to display the bits in the correct order
        sb.reverse();
        return sb.toString();
    
    } // end toString method

    /**
    * Returns a hexadecimal representation of the unsigned binary 
    * number. Uses an underscore to separate each group of 4 
    * characters.
    *
    * @param b The binary number
    * @return The hexadecimal representation of the binary number.
    */
    public static String toHexString(boolean[] b) {
        
        // PROGRAM 1: Student must complete this method
        // Return value is a placeholder.
        // Student should replace with correct return. 
       
        
        StringBuilder sb = new StringBuilder();

        int count = 0;
        int count2 = 0;
        int decimal = 0;
        int power = 0;

        //convert binary to hexadecimal
        for (int i = 0; i <  b.length; i++) {
             if (b[i]) {
                 decimal += Math.pow(2,power);
             }
            power += 1;
            count += 1;
            //every 4 bits, append the corresponding hexadecimal digit then restart the decimal calculation
            if ((count) % 4 == 0 || i == b.length-1) {
                if (decimal == 10) {
                    sb.append("A");
                }
                else if (decimal == 11) {
                    sb.append("B");
                }
                else if (decimal == 12) {
                    sb.append("C");
                }
                else if (decimal == 13) {
                    sb.append("D");
                }
                else if (decimal == 14) {
                    sb.append("E");
                }
                else if (decimal == 15) {
                    sb.append("F");
                }
                else {
                    sb.append(decimal);
                }
                decimal = 0;
                power = 0;
                count2 += 1;
                //Add an underscore every 4 bits (except at the end)

                if (count2 % 4 == 0 && i != b.length - 1) {
                    sb.append("_");
                }

            }
            
        }

        //reverse to display the bits in the correct order
        sb.reverse();
        return sb.toString();
        

    }


} // end Binary class
