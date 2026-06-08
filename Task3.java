public class BankStatementBatchProcessor {
 
   // private int processedCount = 0;  //commented out
   // FIX 1: The line a used int which is not thread-safe. Hence replaced with AtomicInteger
  private AtomicInteger processedCount = new AtomicInteger(0); 
 
    public void process(List<StatementRecord> records) {
        ExecutorService executor = Executors.newFixedThreadPool(10);
 
        for (StatementRecord record : records) {
            executor.submit(() -> {
                processRecord(record);
			//processedCount++;   // <-- inconsistent in production
	// FIX 2:atomic thread-safe increment because the below line is not atomic in multi-threaded environment, 
				processedCount.incrementAndGet();
                
            });
        }
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.MINUTES);
    }
 
    public int getProcessedCount() {
		
        //return processedCount;
	// FIX 3: use .get() to retrieve int value from AtomicInteger
		return processedCount.get();
    }
}
