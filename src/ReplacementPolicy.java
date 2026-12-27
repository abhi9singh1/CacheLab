public interface ReplacementPolicy{
    void accessBlock(int block);
    int getEvictedBlock();
}