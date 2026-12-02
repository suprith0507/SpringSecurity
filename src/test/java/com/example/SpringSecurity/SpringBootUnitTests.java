package com.example.SpringSecurity;

import org.junit.jupiter.api.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class) //only if this is there, @order will work
public class SpringBootUnitTests {



    //@Test  if you give like this it will run this twice. u should either give test or beforeall not both
    @BeforeAll
    //@Order(2)//no impact ordertag is ignored.
    public  static void unitTestCaseBeforeAll(){
        System.out.println("This is executed once before all the testcases1");
    }

    //@Test
    @BeforeAll
    //@Order(3)//no impact ordertag is ignored. //order is not guaranted when having multiple beforeall or afterall
    public static void unitTestCaseBeforeAll2(){
        System.out.println("This is executed once before all the testcases2");
    }

   // @Test
    @BeforeEach
    //@Order(3)//no impact ordertag is ignored. //order is not guaranted when having multiple beforeall or afterall
    public   void unitTestCaseBeforeEach1(){
        System.out.println("This is executed once before each  testcase1");
    }

    //@Test
    @BeforeEach
   // @Order(3)//no impact ordertag is ignored. //order is not guaranted when having multiple beforeall or afterall
    public   void unitTestCaseBeforeEach2(){
        System.out.println("This is executed once before each  testcase2");
    }

    //@Test
    @AfterEach
   // @Order(3)//no impact it is ignored. //order is not guaranted when having multiple beforeall or afterall
    public  void unitTestCaseAfterEach1(){
        System.out.println("This is executed once after each  testcase1");
    }


    //@Test
    @AfterEach
    //@Order(5)//no impact it is ignored. //order is not guaranted when having multiple beforeall or afterall
    public  void unitTestCaseAfterEach2(){
        System.out.println("This is executed once after each  testcase2");
    }

    //@Test
    @AfterAll
   // @Order(5)//no impact it is ignored. //order is not guaranted when having multiple beforeall or afterall
    public  static void unitTestCaseAfterAll(){
        System.out.println("This is executed once after all  testcases");
    }
    @Test
    @DisplayName("my unit testcase1")
    //@Disabled
    @Order(1) //executed first
    @Timeout(5)
    //@RepeatedTest(2)
    @Tag("smoke")
    public void unitTestCase1(){
        System.out.println("unit test case 1");
    }

    @Test
    @DisplayName("my unit testcase2")
    //@Disabled
    @Order(2) //executed first
    @Timeout(5)
   // @RepeatedTest(2)
    @Tag("functional-test")  //spaces are not allowed
    public void unitTestCase2(){
        System.out.println("unit test case 2");
    }

    @Test
    @DisplayName("my unit testcase3")
    //@Disabled
    @Order(3) //executed second
    @Timeout(5)
   // @RepeatedTest(2)
    @Tag("functional-test")
    public void unitTestCase3(){
        System.out.println("unit test case 3");
    }

    @Test
    @DisplayName("my unit testcase4")
    //@Disabled
    @Order(4) //executed third
    @Timeout(5)
    //@RepeatedTest(2)
    @Tag("smoke-test")
    public void unitTestCase4(){
        System.out.println("unit test case 4");
    }

    @Test
    @DisplayName("my unit testcase5")
    @Disabled
    @Order(5) // not executed fifth because disabled
    @Timeout(5)
   // @RepeatedTest(2)
    @Tag("smoke-test")
    public void unitTestCase5(){
        System.out.println("unit test case 5");
    }



}
