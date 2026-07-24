import java.util.Random;

/**
* Simulates the arithmetic and logic unit (ALU) of a processor. 
* Follows the ARMv8 architecture, with the exception of the number of 
* bits used for input and output values. The INT_LENGTH constant
* defines the nubmer of bits used for inputs and output.
*
* The ALU must be implemented using logic operations (AND, OR, NOT) on 
* each set of input bits because the goal of this assignment is to 
* learn about how a computer processor uses logic gates to perform
* arithmetic. The Java arithmetic operators or bitwise operators should
* not be used in this class.
*
* @author Christine Reilly
*/
public class ALU {

    /** Number of bits used to represent an integer in this ALU */
    public static final int INT_LENGTH = 32;

    /** Input A: an INT_LENGTH bit binary value */
    private boolean[] inputA;

    /** Input B: an INT_LENGTH bit binary value */
    private boolean[] inputB;

    /** Output: an INT_LENGTH bit binary value */
    private boolean[] output;

    /** ALU Control input */
    private int control;

    /** Zero flag */
    private boolean zeroFlag;

    /** Carry flag */
    private boolean carryFlag;

    /** Overflow flag */
    private boolean overflowFlag;

    /**
    * Constructor initializes inputs and output to random binary 
    * values, intializes control to 15, initializes all flags to 
    * false. Inputs and output arrays should have the length of the 
    * INT_LENGTH constant.
    */
    public ALU() {
        // PROGRAM 1B: Student must complete this method
        inputA = new boolean[INT_LENGTH]; 
        inputB = new boolean[INT_LENGTH]; 
        output = new boolean[INT_LENGTH]; 
        Random rand = new Random();

        for (int i = 0; i < INT_LENGTH; i++) {
            inputA[i] = rand.nextBoolean();
            inputB[i] = rand.nextBoolean();
        }

        control = 15;
        zeroFlag = false;
        carryFlag = false;
        overflowFlag = false;
        
    } // end ALU constructor

    /**
    * Sets the value of inputA by making a deep copy of the parameter 
    * array into the inputA array.
    *
    * @param b The value to set inputA to
    *
    * @exception IllegalArgumentException if array b does not have length INT_LENGTH
    */
    public void setInputA(boolean[] b) {
        // PROGRAM 1B: Student must complete this method
        if(b.length != INT_LENGTH) {
            throw new IllegalArgumentException(
                "parameter array is not " + INT_LENGTH 
                + " bits. Length is: " + b.length);
        }
        //copy the content into inputA array
        for (int i = 0; i < INT_LENGTH; i++) {
            inputA[i] = b[i];
        }        


    } // end setInputA method

    /**
    * Sets the value of inputB by making a deep copy of the parameter 
    * array into the inputB array.
    *
    * @param b The value to set inputB to
    *
    * @exception IllegalArgumentException if array b does not have length INT_LENGTH
    */
    public void setInputB(boolean[] b) {
        // PROGRAM 1B: Student must complete this method
        if(b.length != INT_LENGTH) {
            throw new IllegalArgumentException(
                "parameter array is not " + INT_LENGTH 
                + " bits. Length is: " + b.length);
        }
        //copy the content into inputB array
        for (int i = 0; i < b.length; i++) {
            inputB[i] = b[i];
        }
    } // end setInputB method

    /**
    * Sets the value of the control line to one of the following 
    * values. Note that we are not implementing all possible control 
    * line values.
    * 0 for AND;
    * 1 for OR;
    * 2 for ADD;
    * 6 for SUBTRACT;
    * 7 for PASS INPUT B.
    *
    * @param c The value to set the control to.
    * @exception IllegalArgumentException if c is not 0, 1, 2, 6, or 7.
    */
    public void setControl(int c) {
        // PROGRAM 1B: Student must complete this method
        if(c != 0 && c!= 1 && c != 2 && c!= 6 && c != 7) {
            throw new IllegalArgumentException(
                "Invalid control line. Control line is not 0, 1, 2, 6, or 7. Control line is: " + c);
        }
        control = c;

    } // end setControl method

    /**
    * Returns a deep copy of the value in the output.
    *
    * @return The value in the output
    */
    public boolean[] getOutput() {
        // PROGRAM 1B: Student must complete this method
        // Return value is a placeholder.
        // Student should replace with correct return.
        
        boolean[] outputval = new boolean[INT_LENGTH]; 


        //copy the content into output array
        for (int i = 0; i < INT_LENGTH; i++) {
            outputval[i] = output[i];
        }


        return outputval;

    } // end getOutput method

    /**
    * Returns the value of the zero data member. The zero data member 
    * is true when the result of the most recent operation was zero.
    *
    * @return The value of the zeroFlag data member
    */
    public boolean getZeroFlag() {
        // PROGRAM 1B: Student must complete this method
        // Return value is a placeholder.
        // Student should replace with correct return.
        return zeroFlag;

    } // end getZeroFlag method

    /**
    * Returns the value of the carryFlag data member. The carryFlag 
    * data member is true when the result of the most recent ALU 
    * addition operation had a carry out of the most significant bit.
    *
    * @return The value of the carryFlag data member
    */
    public boolean getCarryFlag() {
        // PROGRAM 1B: Student must complete this method
        // Return value is a placeholder.
        // Student should replace with correct return.
        return carryFlag;
        
    } // end getCarryFlag method

    /**
    * Returns the value of the overflowFlag data member. The 
    * overflowFlag is true when the result of the most recent ALU 
    * addition operation has a result that is overflow when the 
    * operands are interpreted as signed integers.
    *
    * @return The value of the overflowFlag data member
    */
    public boolean getOverflowFlag() {
        // PROGRAM 1B: Student must complete this method
        // Return value is a placeholder.
        // Student should replace with correct return.
        return overflowFlag;
        
    } // end getOverflowFlag method

    /**
    * Activates the ALU so that the ALU performs the operation 
    * specified by the control data member on the two input values. 
    * When this method is finished, the output data member contains 
    * the result of the operation.
    *
    * @exception RuntimeException if the control data member is not a valid operation code.
    */
    public void activate() {
        // PROGRAM 1B: Student must complete this method
        // 0 for AND;
        // * 1 for OR;
        // * 2 for ADD;
        // * 6 for SUBTRACT;
        // * 7 for PASS INPUT B.
        if (control == 0) {
            and();
        }else if (control == 1) {
            or();
        }else if (control == 2) {
            add();
        }else if (control == 6) {
            sub();
        }else if (control == 7) {
            passB();
        }else {
            throw new IllegalArgumentException(
                "Invalid control line. Control line is not 0, 1, 2, 6, or 7. Control line is: " + control);
        }
    } // end activate method

    /**
    * Performs the bitwise AND operation.
    */
    private void and() {
        zeroFlag = true;
        // PROGRAM 1B: Student must complete this method
        for (int i = 0; i < INT_LENGTH; i++) {
            output[i] = inputA[i] && inputB[i];
            if (output[i])
                zeroFlag = false; 
        }
    } // end and method

    /**
    * Performs the bitwise OR operation
    */
    private void or() {
        // PROGRAM 1B: Student must complete this method
        zeroFlag = true;

        for (int i = 0; i < INT_LENGTH; i++) {
            output[i] = inputA[i] || inputB[i];
            if (output[i]){
                zeroFlag = false; 
            }       
        }
    } // end or method

    /**
    * Performs the addition operation using ripple-carry addition of each bit.
    */
    private void add() {
        // PROGRAM 1B: Student must complete this method
        boolean carryIn = false;
        zeroFlag = true;
        carryFlag = false;
        overflowFlag = false;
        for (int i = 0 ; i < INT_LENGTH; i++) {
            //add each bit from the inputs
            boolean[] result = addBit(inputA[i],inputB[i],carryIn);
            output[i] = result[0];
            carryIn = result[1];
            //if the output has a 1, then the zeroflag is false
            if (output[i]) {
                zeroFlag = false;
            }
        }
        carryFlag = carryIn;
        // Check for overflow: if the signs of the inputs are the same and the sign of the result is different
        if ((inputA[INT_LENGTH-1] == inputB[INT_LENGTH-1]) && (output[INT_LENGTH-1] != inputB[INT_LENGTH-1])) {
            overflowFlag = true; // Overflow occurs
        }
    

    } // end add method

    /**
    * Performs the subtraction operation using a ripple-carry adder. In order
    * to perform subtraction, set the first carry-in to 1 and invert the bits
    * of inputB.
    */
    private void sub() {
        // PROGRAM 1B: Student must complete this method
        // Invert inputB for two's complement
        boolean[] negB = new boolean[INT_LENGTH];
        for (int i = 0; i < INT_LENGTH; i++) {
            negB[i] = !inputB[i]; // NOT operation
        }
        // Add 1 (carry-in is true)
        boolean carryIn = true; 
        zeroFlag = true;
        carryFlag = false;
        overflowFlag = false;

        // add inputA + (-inputB) 
        for (int i =  0; i < INT_LENGTH; i++) {
            boolean[] sum = addBit(inputA[i], negB[i], carryIn);
            output[i] = sum[0];
            carryIn = sum[1];
            if (output[i]) {
                zeroFlag = false;
            }
        }
        carryFlag = carryIn; // Set carryFlag based on the last carry out

        if ((inputA[INT_LENGTH-1] == negB[INT_LENGTH-1]) && (output[INT_LENGTH-1] != negB[INT_LENGTH-1])) {
            overflowFlag = true; // Overflow occurs
        }
    } // end sub method


    /**
    * Copies inputB to the output.
    */
    private void passB() {
        // PROGRAM 1B: Student must complete this method
        zeroFlag = true;

        for (int i = 0; i < INT_LENGTH; i++){
            output[i] = inputB[i];
            if (output[i]) {
                zeroFlag = false; 
            }
        }
        
    } // end passB method

    /**
    * Simulates a 1-bit adder.
    *
    * @param a Represents an input bit
    * @param b Represents an input bit
    * @param c Represents the carry in bit
    * @return An array of length 2, index 0 holds the output bit and index 1
    * holds the carry out
    */
    private boolean[] addBit(boolean a, boolean b, boolean c) {
        // PROGRAM 1B: Student must complete this method
        boolean sum = false; //result of the bit addition
        boolean carryOut = false; //the carryout bit
        
        //if the case is 1+1
        if (a && b) {
            //if carryin is 1 the sum will be 1 with the carryout true(1)
            //if the carryin is 0, the sum will be 0 with the carry out true(1)
            //sum = carry-in(c) 
            sum = c;
            carryOut = true;
        }
        // if the case is 1+0 or 0+1
        else if (a || b){
            //if the carryin is 0, sum is 1 with carryout false(0)
            //if carryin is 1, sum is 0 with carryout true(1)
            //carryin = carry out, sum = !carryin
            sum = !c;
            carryOut = c;
        }
        // if the case is 0 + 0
        else if (!a && !b) {
            //since 0+0 is 0, the sum will be whatever the carry in is with the carryout false(0)
            sum = c;
            carryOut = false;
        }

        return new boolean[]{sum, carryOut};
    } // end addBit method

} // end ALU class
