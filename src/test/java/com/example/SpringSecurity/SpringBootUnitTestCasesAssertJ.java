package com.example.SpringSecurity;

//import org.junit.jupiter.api.Assertions;
import static org.assertj.core.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SpringBootUnitTestCasesAssertJ {


    @Test
    public void myUnitTestCase1_Junit_Assertions(){

        int a=2;
        int b=4;
        int result =sumUp(a,b);

        //Assertions.assertEquals(6,result); //Junit Assertion. less flexible .less fluid. no chaining. not suitable for complex operations.

    }

    @Test
    public void myUnitTestCase2_AssertJ_Assertions(){

        int a=2;
        int b=4;
        int result =sumUp(a,b);

       // Assertions.assertEquals(6,result); //Junit Assertion. less flexible .less fluid. no chaining. not suitable for complex operations.
      assertThat(result).isEqualTo(6).isCloseTo(7,within(1));

    }

    @Test
    public void myUnitTestCase3_AssertJ_Exception_Assertions(){

        int a=2;
        int b=0;
        //int result =divideByZero(a,b);

        assertThatThrownBy(()->{divideByZero(a,b);}).isInstanceOf(ArithmeticException.class).hasMessage("Boss you cant divide by zero");



    }

    public int sumUp(int a ,int b)
    {
        return a+b;
    }

    public int divideByZero( int a , int b){

        try {
            return a / b;
        }
        catch (ArithmeticException e){
            throw new ArithmeticException("Boss you cant divide by zero");

        }

        }


}

