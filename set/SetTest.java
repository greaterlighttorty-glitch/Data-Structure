import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SetTest {



        @Test
        public void testThatSetIsEmptyWhenItIsCreated() {
            Set set = new Set();
            assertTrue(set.isEmpty());
        }

        @Test
        public void testThatElementCanBeAddedToTheSet() {
            Set set = new Set();
            set.add("Gle");
            assertFalse(set.isEmpty());
        }

        @Test
        public void testThatSizeIsIncreasedWhenAnElementIsAddedToTheSet() {
            Set set = new Set();
            set.add("Gle");
            assertEquals(1, set.size());
        }

        @Test
        public void testThatSetSizeWillNotIncreaseWhenADuplicatedElementIsFound() {
            Set set = new Set();
            set.add("Gle");
            set.add("Gle");
            assertEquals(1, set.size());
        }

        @Test
        public void testThatSetWillReturnFalseWhenAddingAnAlreadyExistingElement() {
            Set set = new Set();
            set.add("Gle");
            assertFalse(set.add("Gle"));
        }

        @Test
        public void testThatSetWillReturnTrueWhenElementDoesNotExist() {
            Set set = new Set();
            assertTrue(set.add("Gle"));
        }

        @Test
        public void testThatSetContainsAnElementWhenItAlreadyExist() {
            Set set = new Set();
            set.add("Gle");
            assertTrue(set.contains("Gle"));
        }

        @Test
        public void testThatSetDoesNotContainElementThaDoesNotExist() {
            Set set = new Set();
            assertFalse(set.contains("Gle"));
        }

        @Test
        public void testThatSetSizeDecreasesWhenAnElementIsRemoved() {
            Set set = new Set();
            set.add("Gle");
            set.add("Deo");
            set.remove("Gle");
            assertEquals(1, set.size());
        }

        @Test
        public void testThatItDoesNotContainAnElementWhenItIsRemoved() {
            Set set = new Set();
            set.add("Gle");
            set.remove("Gle");
            assertFalse(set.contains("Gle"));
        }

        @Test
        public void testThatSetIsEmptyWhenSetIsCleared() {
            Set set = new Set();
            set.add("Gle");
            set.add("Gle");
            set.clear();
            assertTrue(set.isEmpty());
            assertEquals(0, set.size());
        }
}

