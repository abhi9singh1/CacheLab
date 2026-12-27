import java.util.LinkedList;

public class LRUPolicy implements ReplacementPolicy{
    private LinkedList<Integer> lruList;

    public LRUPolicy(){
        this.lruList = new LinkedList<>();
    }

    @Override
    public void accessBlock(int block){
        if(lruList.contains(block)){
            lruList.remove(Integer.valueOf(block));
        }
        lruList.addLast(block);
    }
    @Override
    public int getEvictedBlock(){
        return lruList.removeFirst();
    }
}