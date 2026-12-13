//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TransactionQueue transactionQueue = new TransactionQueue();
        TransactionProducer producer = new TransactionProducer(transactionQueue);

        Thread producerThread = new Thread(producer, "transaction-producer");
        producerThread.start();

        try {
            for (int i = 0; i < 20; i++) {
                Transaction transaction = transactionQueue.takeTransaction();
                System.out.println("Consumed: " + transaction);
            }

            producerThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}