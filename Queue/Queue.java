public class Queue {

    private int numberOfElement;
    private String[] elements;

    public Queue(int queueSize) {

        elements = new String[queueSize];
    }

    public boolean isEmpty(){

        return numberOfElement == 0;
    }

    public void offer(String element) {
        if(numberOfElement == elements.length){
            throw new IllegalStateException("Queue is full");
        }
        elements[numberOfElement] = element;
        numberOfElement++;
    }
    public String poll(){
        if (isEmpty()){
            throw new IllegalStateException("Cannot Poll From An Empty Queue");
        }
        return elements[--numberOfElement];
    }
    public int size(){
        return numberOfElement;
    }
    public String peek(){
        if(numberOfElement == 0){
            return  null;
        }

        return elements[0];
    }
}
