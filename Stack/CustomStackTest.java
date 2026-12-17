package myStack;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.Stack;

import static org.junit.jupiter.api.Assertions.*;

class CustomStackTest {

    CustomStack myStack;

    @BeforeEach
    public void setup(){
        myStack = new CustomStack(5);
    }

    @Test
    public void testThatMyStackIsEmpty(){

        assertTrue(myStack.isEmpty());
    }


    @Test
    public void testThatOneElementIsPushedIntoTheStack_theStackSizeIncreasedByOne(){
        myStack.push("Gle");

        assertEquals(1, myStack.size());
    }
    @Test
    public void testThatTwoElementArePushedIntoTheStack_theStackSizeIncreasesByTwo(){
        myStack.push("Gle");
        myStack.push("Deo");

        assertEquals(2, myStack.size());
    }
    @Test
    public void testThatOneElementIsPoppedOutFromTheStack_theStackSizeIsDecreasedByOne(){
        myStack.push("Gle");
        myStack.push("Gle");
        myStack.pop();

        assertEquals(1, myStack.size());
    }
    @Test
    public void testThatTwoElementIsPoppedOutFromTheStack_theStackSizeIsDecreasedByTwo(){
        myStack.push("Gle");
        myStack.push("Deo");
        myStack.pop();
        myStack.pop();

        assertEquals(0, myStack.size());
    }


}