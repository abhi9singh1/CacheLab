import java.util.ArrayList;

public class Cache{
    private int capacity;
    private ArrayList<Integer> blocks;
    private ReplacementPolicy policy;
    private int evictions;
    private boolean verbose;

    public Cache(int capacity, ReplacementPolicy policy){
        this(capacity, policy, true);
    }
    public Cache(int capacity, ReplacementPolicy policy, boolean verbose){
        if(capacity <= 0){
            throw new IllegalArgumentException("Cache capacity must be greater than 0.");
        }
        if(policy == null){
            throw new IllegalArgumentException("Replacement policy cannot be null.");
        }
        this.capacity = capacity;
        this.blocks = new ArrayList<>();
        this.policy = policy;
        this.verbose = verbose;
        this.evictions = 0;

    }
    public void displayCache(){
        if(verbose){
            System.out.println("Cache: " + blocks);
        }
    }
    public void addBlock(int block){
        if(containsBlock(block)){
            if(verbose){
                System.out.println("Block " + block + " already exists in cache.");
            }
            return;
        }

        if(blocks.size() >= capacity){
            int oldest = policy.getEvictedBlock();
            blocks.remove(Integer.valueOf(oldest));
            evictions++;
            if(verbose){
                System.out.println("Evicted block: " + oldest + ".");
            }
        }
        
        blocks.add(block);
        policy.accessBlock(block);
        if(verbose){
             System.out.println("Block " + block + " added to cache.");
        }
    }
    public boolean containsBlock(int block){
        // for(int i=0; i<blocks.size(); i++){
        //     if(blocks.get(i) == block){
        //         return true;
        //     }
        // }
        return blocks.contains(block);
    }
    public int getSize(){
        return blocks.size();
    }
    public void recordHit(int block){
        policy.accessBlock(block);
    }
    public int getEvictions(){
        return evictions;
    }
}
