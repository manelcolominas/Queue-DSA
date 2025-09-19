public class QueueImpl<E> implements Queue<E>{
    private E[] data;
    private int p;

    public QueueImpl(int len) {
        this.p = 0;
        this.data = (E[])new Object[len];
    }

    public void push(E e) throws FullQueueException {
        // TO-DO
        if (isFull()) throw new FullQueueException();

        this.data[this.p++]=e;

    }


    public E pop() throws EmptyQueueException {
        // TO-DO
        return null;
    }

    private boolean isFull() {
        if (this.p == this.data.length) return true;
        else return false;
    }

    private boolean isEmpty() {
        if (this.p == 0) return true;
        else return false;
    }

    public int size() {
        //TO-DO
        return this.p;
    }
}