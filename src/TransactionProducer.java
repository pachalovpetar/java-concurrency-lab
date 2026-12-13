import java.util.concurrent.ThreadLocalRandom;

public class TransactionProducer implements Runnable {

    private final TransactionQueue transactionQueue;

    public TransactionProducer(TransactionQueue transactionQueue) {
        this.transactionQueue = transactionQueue;
    }

    @Override
    public void run() {
        ThreadLocalRandom random = ThreadLocalRandom.current();

        for (int i = 1; i <= 20; i++) {

            long id = i;
            double amount = random.nextDouble(1, 1000);
            String accountNumber = "ACC" + random.nextInt(1000, 9999);

            Transaction transaction = new Transaction(id, amount, accountNumber);

            try {
                transactionQueue.addTransaction(transaction);
                System.out.println("Produced: " + transaction);

                if (i < 20 ) {
                    Thread.sleep(500); // Simulate some delay in producing transactions
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
