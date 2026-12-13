import java.util.concurrent.ArrayBlockingQueue;

public class TransactionQueue {

    private final ArrayBlockingQueue<Transaction> queue = new ArrayBlockingQueue<>(5);

    public void addTransaction(Transaction transaction) throws InterruptedException {
        queue.put(transaction);
    }

    public Transaction takeTransaction() throws InterruptedException {
        return queue.take();
    }
}
