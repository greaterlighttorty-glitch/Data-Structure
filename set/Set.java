import java.util.ArrayList;

public class Set {


    private ArrayList<String> elements = new ArrayList<>();

        public boolean isEmpty() {
            return elements.isEmpty();
        }

        public int size() {
            return elements.size();
        }

        public boolean add(String element) {
            if (elements.contains(element)) {
                return false;
            }

            elements.add(element);
            return true;
        }

        public boolean contains(String element) {
            return elements.contains(element);
        }

        public boolean remove(String element) {

            return elements.remove(element);
        }

        public void clear() {

            elements.clear();
        }
}

