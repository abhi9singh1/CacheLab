public class CacheSimulator{
    private Cache cache;
    private ReplacementPolicy policy;
    private int hits;
    private int misses;
    private boolean verbose;
    public CacheSimulator(int capacity, String policytype){
        this(capacity, policytype, true);
    }
    public CacheSimulator(int capacity, String policyType, boolean verbose){
        if(policyType == null){
            throw new IllegalArgumentException("Policy cannot be null.");
        }
        if(policyType.equalsIgnoreCase("FIFO")){
            this.policy = new FIFOPolicy();
        }
        else if(policyType.equalsIgnoreCase("LRU")){
            this.policy = new LRUPolicy();
        }
        else{
            throw new IllegalArgumentException("Invalid replacement policy type. Choose either FIFO or LRU.");
        }
        this.verbose = verbose;
        this.cache = new Cache(capacity,this.policy, verbose);
        this.hits = 0;
        this.misses = 0;
    }

    public void accessBlock(int block){
        if(cache.containsBlock(block)){
            hits++;
            if(verbose)
                System.out.println("Cache hit for block " + block + ".");
            cache.recordHit(block);
        }
        else{
            misses++;
            if(verbose)
                System.out.println("Cache miss for block " + block + ".");
            cache.addBlock(block);
        }
        if(verbose)
            cache.displayCache();
    }

    public void displayStats(){
        if(!verbose){
            return;
        }
        System.out.println("Total accesses: " + (hits + misses));
        System.out.println("Cache hits: " + hits);
        System.out.println("Cache misses: " + misses);
        System.out.println("Cache evictions: " + cache.getEvictions());
        System.out.println("Hit ratio: " + getHitRatio());
        System.out.println("Miss ratio: " + getMissRatio());
        System.out.println("Average Memory Access Time (AMAT): " + calculateAMAT(1, 100) + " ns");
    }

    public double getHitRatio(){
        if(hits + misses == 0){
            return 0.0;
        }
        return (double)(hits) / (double)(hits + misses);
    }

    public double getMissRatio(){
        if(hits + misses == 0){
            return 0.0;
        }
        return (double)(misses) / (double)(hits + misses);
    }

    public double calculateAMAT(double hitTime, double missPenalty){
        return hitTime + (getMissRatio() * missPenalty);
    }

    public int getHits() {
        return hits;
    }

    public int getMisses(){
        return misses;
    }

    public int getEvictions(){
        return cache.getEvictions();
    }
}