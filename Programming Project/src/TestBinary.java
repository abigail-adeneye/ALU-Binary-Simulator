/**
* A test program for the Binary class in CS318 Programming Assignment 1.
* You should also write your own tests. The assignment will be graded using a
* different test program. This program tests all of the methods that you are
* required to implement, but it does not test all possible situations. Consider
* the edge cases that might occur and make sure that your code can handle those
* cases.
*
* @author Christine Reilly
*/

import java.util.Arrays;

public class TestBinary {
    
    /**
    * Test the methods that return string representations of the number.
    */
    private static void testToString() {
        System.out.println("***** Testing to string methods....");

        String binString; // string representation of a binary number
        String hexString; // string representation of a hexadecimal number
        
        // Set test numbers
        boolean[] binNum1 = new boolean[32]; // a binary number
        for(int i = 0; i < binNum1.length; i++) {
            if((i+1) % 4 == 0)
                binNum1[i] = true;
            else
                binNum1[i] = false;
        }
        
        boolean[] binNum2 = {true,true,true,true, false,false,false,false, false,false,true,false, false,true,false,true, false,true};
        
        // test toString method
        binString = Binary.toString(binNum1);
        if(!binString.equals("1000_1000_1000_1000_1000_1000_1000_1000")) {
            System.out.println("FAIL Test 1:");
            System.out.println("    binary string from code: " + binString);
            System.out.println("    correct binary string: 1000_1000_1000_1000_1000_1000_1000_1000");
        } else {
            System.out.println("PASSED Test 1");        
        }

        binString = Binary.toString(binNum2);
        if(!binString.equals("10_1010_0100_0000_1111")) {
            System.out.println("FAIL Test 2:");
            System.out.println("    binary string from code: " + binString);
            System.out.println("    correct binary string: 10_1010_0100_0000_1111");
        } else {
            System.out.println("PASSED Test 2");        
        }
    
        // test toHexString method
        hexString = Binary.toHexString(binNum1);
        if(!hexString.equals("8888_8888")) {
            System.out.println("FAIL Test 3:");
            System.out.println("    hex string from code: " + hexString);
            System.out.println("    correct hex string: 8888_8888");
        } else {
            System.out.println("PASSED Test 3");
        }

        hexString = Binary.toHexString(binNum2);
        if(!hexString.equals("2_A40F")) {
            System.out.println("FAIL Test 4:");
            System.out.println("    hex string from code: " + hexString);
            System.out.println("    correct hex string: 2_A40F");
        } else {
            System.out.println("PASSED Test 4");
        }

        System.out.println(".... Finished to string methods *****\n");
    } // end testToString method
        
    /**
    * Test the methods for working with unsigned numbers.
    */
    private static void testUnsigned() {
        System.out.println("***** Testing unsigned numbers ....");

        long decNum; // a decimal number
        boolean[] binNum; // a binary number

        // Set test numbers for 32-bit test
        long decNum1 = 2290649224L;
        boolean[] binNum1 = new boolean[32]; // a binary number

        for(int i = 0; i < binNum1.length; i++) {
            if((i+1) % 4 == 0)
                binNum1[i] = true;
            else
                binNum1[i] = false;
        }
        
        // test uDecToBin method
        binNum = Binary.uDecToBin(74951, 32);
        boolean[] correct1 = {true,true,true,false, false,false,true,true, false,false,true,false, false,true,false,false, true,false,false,false, false,false,false,false, false,false,false,false, false,false,false,false};
        if(!Arrays.equals(binNum, correct1)) {
            System.out.println("FAIL Test 1:");
            System.out.println("    binary array from code: " + Arrays.toString(binNum));
            System.out.println("    correct binary array: " + Arrays.toString(correct1));
        } else {
            System.out.println("PASSED Test 1");
        }

        // test binToUDec method
        decNum = Binary.binToUDec(binNum1);
        if(!(decNum == decNum1)) {
            System.out.println("FAIL Test 2:");
            System.out.println("    decimal number from code: " + decNum);
            System.out.println("    correct decimal number: " + decNum1);
        } else {
            System.out.println("PASSED Test 2");
        }
        
        // set test numbers for 10-bit test
        long decNum2 = 757;
        boolean[] binNum2 = {true,false,true,false, true,true,true,true, false,true};
        
        // test uDecToBin method
        binNum = Binary.uDecToBin(527, 10);
        boolean[] correct2 = {true,true, true,true,false,false, false,false,false,true};
        if(!Arrays.equals(binNum, correct2)) {
            System.out.println("FAIL Test 3:");
            System.out.println("    binary array from code: " + Arrays.toString(binNum));
            System.out.println("    correct binary array: " + Arrays.toString(correct2));
        } else {
            System.out.println("PASSED Test 3");
        }

        // test binToUDec method
        decNum = Binary.binToUDec(binNum2);
        if(!(decNum == decNum2)) {
            System.out.println("FAIL Test 4:");
            System.out.println("    decimal number from code: " + decNum);
            System.out.println("    correct decimal number: " + decNum2);
        } else {
            System.out.println("PASSED Test 4");
        }
        
        System.out.println(".... Finished unsigned numbers *****\n");
    } // end testUnsigned method
    
    /**
    * Test the methods for working with signed numbers.
    */
    private static void testSigned() {
        System.out.println("***** Testing signed numbers ....");
        
        long decNum; // a decimal number
        boolean[] binNum; // a binary number

        // Set test numbers
        long decNum1 = -2004318072;
        boolean[] binNum1 = new boolean[32]; // a binary number

        for(int i = 0; i < binNum1.length; i++) {
            if((i+1) % 4 == 0)
                binNum1[i] = true;
            else
                binNum1[i] = false;
        }
        
        binNum = Binary.sDecToBin(-74951, 32);
        boolean[] correct1 = {true,false,false,true, true,true,false,false, true,true,false,true, true,false,true,true, false,true,true,true, true,true,true,true, true,true,true,true, true,true,true,true};
        if(!Arrays.equals(binNum, correct1)) {
            System.out.println("FAIL Test 1:");
            System.out.println("    binary array from code: " + Arrays.toString(binNum));
            System.out.println("    correct binary array: " + Arrays.toString(correct1));
        } else {
            System.out.println("PASSED Test 1");
        }

        decNum = Binary.binToSDec(binNum1);
        if(!(decNum == decNum1)) {
            System.out.println("FAIL Test 2:");
            System.out.println("    decimal number from code: " + decNum);
            System.out.println("    correct decimal number: " + decNum1);
        } else {
            System.out.println("PASSED Test 2");
        }
        
        // test positive signed numbers
        long decNum2 =1145324612L;
        boolean[] binNum2 = {false,false,true,false, false,false,true,false, false,false,true,false, false,false,true,false, false,false,true,false, false,false,true,false, false,false,true,false, false,false,true,false};

        binNum = Binary.sDecToBin(286331153, 32);
        boolean[] correct2 = {true,false,false,false, true,false,false,false, true,false,false,false, true,false,false,false, true,false,false,false, true,false,false,false, true,false,false,false, true,false,false,false};
        if(!Arrays.equals(binNum, correct2)) {
            System.out.println("FAIL Test 3:");
            System.out.println("    binary array from code: " + Arrays.toString(binNum));
            System.out.println("    correct binary array: " + Arrays.toString(correct2));
        } else {
            System.out.println("PASSED Test 3");
        }

        decNum = Binary.binToSDec(binNum2);
        if(!(decNum == decNum2)) {
            System.out.println("FAIL Test 4:");
            System.out.println("    decimal number from code: " + decNum);
            System.out.println("    correct decimal number: " + decNum2);
        } else {
            System.out.println("PASSED Test 4");
        }

        // set test numbers for 10-bit test
        long decNum3 = -267;
        boolean[] binNum3 = {true,false,true,false, true,true,true,true, false,true};
        
        // test uDecToBin method
        binNum = Binary.sDecToBin(-497, 10);
        boolean[] correct3 = {true,true,true,true, false,false,false,false, false,true};
        if(!Arrays.equals(binNum, correct3)) {
            System.out.println("FAIL Test 5:");
            System.out.println("    binary array from code: " + Arrays.toString(binNum));
            System.out.println("    correct binary array: " + Arrays.toString(correct3));
        } else {
            System.out.println("PASSED Test 5");
        }

        // test binToUDec method
        decNum = Binary.binToSDec(binNum3);
        if(!(decNum == decNum3)) {
            System.out.println("FAIL Test 6:");
            System.out.println("    decimal number from code: " + decNum);
            System.out.println("    correct decimal number: " + decNum3);
        } else {
            System.out.println("PASSED Test 6");
        }

        System.out.println(".... Finished signed numbers *****\n");
    } // end testSigned method
    
    /**
    * Tests the exceptions thrown by the Binary methods.
    */
    public static void testExceptions() {
        System.out.println("***** Testing exceptions ....");
        System.out.println("You should see PASS messages A through F:");

        boolean[] binNum; // a binary number
        long decNum; // a decimal number
        
        boolean[] binNum1 = {true, true,true,false,false, true,true,false,false, true,true,false,false, true,true,false,false, true,true,false,false, true,true,false,false, true,true,false,false, true,true,false,false};
        
        try {
            decNum = Binary.binToSDec(binNum1);
        } catch(IllegalArgumentException e) {
            System.out.println("PASS A");
        }

        try {
            decNum = Binary.binToUDec(binNum1);
        } catch(IllegalArgumentException e) {
            System.out.println("PASS B");
        }

        try {
            binNum = Binary.uDecToBin(4300000000L, 32);
        } catch(IllegalArgumentException e) {
            System.out.println("PASS C");
        }

        try {
            binNum = Binary.sDecToBin(2300000000L, 32);
        } catch(IllegalArgumentException e) {
            System.out.println("PASS D");
        }
        
        try {
            binNum = Binary.sDecToBin(-74951, 33);
        } catch(IllegalArgumentException e) {
            System.out.println("PASS E");
        }        

        try {
            binNum = Binary.uDecToBin(74951, 33);
        } catch(IllegalArgumentException e) {
            System.out.println("PASS F");
        }        

        System.out.println(".... Finished exceptions *****\n");
        
    } // end testExceptions method
    
    public static void main(String[] args) {
        testToString();
        testUnsigned();
        testSigned();
        testExceptions();
    } // end main method
}
