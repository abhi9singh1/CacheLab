public class ComparisonRunner{
    public static void compare(int capacity, int[] sequence){
        CacheSimulator fifo = new CacheSimulator(capacity, "FIFO", false);
        CacheSimulator lru = new CacheSimulator(capacity, "LRU" , false);

        for(int block : sequence){
            fifo.accessBlock(block);
            lru.accessBlock(block);
        }

        System.out.println("====================CACHE MEMORY COMPARISON==============");
        System.out.println("Workload access: " + sequence.length);
        System.out.println("Cache capacity: " + capacity);
        System.out.printf("%-18s %-15s %-15s%n", "METRIC", "FIFO", "LRU");
        System.out.printf("%-18s %-15d %-15d%n", "Hits", fifo.getHits(), lru.getHits() );
        System.out.printf("%-18s %-15d %-15d%n", "Misses", fifo.getMisses(), lru.getMisses() );
        System.out.printf("%-18s %-15d %-15d%n", "Evictions", fifo.getEvictions(), lru.getEvictions() );
        System.out.printf("%-18s %-15.4f %-15.4f%n", "Hit Ratio", fifo.getHitRatio(), lru.getHitRatio() );
        System.out.printf("%-18s %-15.4f %-15.4f%n", "Miss Ratio", fifo.getMissRatio(), lru.getMissRatio() );
        System.out.printf("%-18s %-15.2f %-15.2f%n", "AMAT", fifo.calculateAMAT(1,100), lru.calculateAMAT(1,100) );
        System.out.println("===========================================================");

    }
}