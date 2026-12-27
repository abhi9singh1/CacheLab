import java.util.Random;

public class WorkloadGenerator{
    private static Random random = new Random();

    public static int[] generateSequential(int count){
        checkCount(count);

        int[] sequence = new int[count];
        for(int i=0; i<count; i++){
            sequence[i] = i+1;
        }
        return sequence;
    }

    public static int[] generateRandom(int count, int maxBlock){
        checkCount(count);
        if(maxBlock< 0){
            throw new IllegalArgumentException("Maxblock should be greater then zero.");
        }
        int[] sequence = new int[count];
        for(int i=0; i<count; i++){
            sequence[i] = random.nextInt(maxBlock) +1;
        }
        return sequence;
    }

    public static int[] generateRepeated(int count, int [] block){
        checkCount(count);
        if(block == null || block.length==0){
            throw new IllegalArgumentException("Block array cannot be empty.");
        }
        int[] sequence = new int[count];
        for(int i=0; i<count; i++){
            sequence[i] = block[i % block.length];
        }
        return sequence;
    }

    public static int[] generateLocalityBased(int count, int maxBlock, int workingSetSize){
        checkCount(count);
        if(maxBlock < 0 || workingSetSize < 0 || maxBlock < workingSetSize){
            throw new IllegalArgumentException("Invalid locality parameters.");
        }
        int[] sequence = new int[count];
        int start = random.nextInt(maxBlock - workingSetSize + 1) + 1;
        for(int i=0; i<count; i++){
            if(random.nextDouble() < 0.8){
                sequence[i] = random.nextInt(workingSetSize) + start;
            }
            else{
                sequence[i] = random.nextInt(maxBlock) + 1;
            }
        }
        return sequence;
    }

    private static void checkCount(int count){
        if(count<0){
            throw new IllegalArgumentException("Count can't be negative");
        }
    }
}