import java.util.Queue;
import java.util.LinkedList;

public class FIFOPolicy implements ReplacementPolicy{
    private Queue<Integer> fifoQueue;

    public FIFOPolicy(){
        this.fifoQueue = new LinkedList<>();
    }

    @Override 
    public void accessBlock(int block){
        if(!fifoQueue.contains(block)){
            fifoQueue.add(block);
        }
    }
    @Override
    public int getEvictedBlock(){
        return fifoQueue.remove();
    }
}
