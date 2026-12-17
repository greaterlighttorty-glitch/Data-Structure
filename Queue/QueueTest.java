import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class QueueTest {

    Queue myQueue;

    @BeforeEach
    public void setup() {
        myQueue = new Queue(5);
    }

    @Test
    public void testThatMyQueueIsEmpty() {

        assertTrue(myQueue.isEmpty());
    }


    @Test
    public void testThatOneElementIsPushedIntoTheQueue_theQueueSizeIncreasedByOne() {
        myQueue.offer("Gle");

        assertEquals(1, myQueue.size());
    }

    @Test
    public void testThatTwoElementAreOfferedIntoTheQueue_theQueueSizeIncreasesByTwo() {
        myQueue.offer("Gle");
        myQueue.offer("Deo");

        assertEquals(2, myQueue.size());
    }

    @Test
    public void testThatOneElementIsPolledOutFromTheQueue_theQueueSizeIsDecreasedByOne() {
        myQueue.offer("Gle");
        myQueue.offer("Gle");
        myQueue.poll();

        assertEquals(1, myQueue.size());
    }

    @Test
    public void testThatTwoElementIsPolledOutFromTheQueue_theQueueSizeIsDecreasedByTwo() {
        myQueue.offer("Gle");
        myQueue.offer("Gle");
        myQueue.poll();
        myQueue.poll();

        assertEquals(0, myQueue.size());
    }

    @Test
    public void testThatWhenDifferentElementIsPutIntoTheStack_theStackIsFull() {
        myQueue.offer("Deo");
        myQueue.offer("Gle");
        myQueue.offer("Deo");
        myQueue.offer("Gle");

        try {
            myQueue.offer("Gle");
        } catch (IllegalStateException Gle) {
            assertEquals("Stack is full", Gle.getMessage());
        }
    }

    @Test
    public void testThatWhenDifferentElementIsOfferedIntoTheStack_theStackCanPeek() {
        myQueue.offer("Gle");
        myQueue.offer("Deo");

        String val = myQueue.peek();


        assertEquals("Gle", myQueue.peek());
        assertEquals(2, myQueue.size());

    }

    @Test
    public void testThatWhenDifferentElementIsPulledOutOfTheStack_theStackIsEmpty() {
        myQueue.offer("Deo");
        myQueue.offer("Gle");
        myQueue.offer("Deo");
        myQueue.offer("Gle");
        myQueue.poll();
        myQueue.poll();
        myQueue.poll();
        myQueue.poll();

        assertEquals(0, myQueue.size());

    }

}







