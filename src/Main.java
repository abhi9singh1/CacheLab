import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter cache capacity: ");
            int capacity = sc.nextInt();
            System.out.println("Enter number of memory accesses: ");
            int count = sc.nextInt();
            if(capacity <= 0 || count<0){
                throw new IllegalArgumentException("Invalid capacity or access count.");
            }
            System.out.println("\nChoose workload type:");
            System.out.println("1. Sequential");
            System.out.println("2. Random");
            System.out.println("3. Repeated");
            System.out.println("4. Locality-based");
            System.out.println("Enter Choice:");
            int choice = sc.nextInt();

            int [] sequence;
            switch(choice){
                case 1: sequence = WorkloadGenerator.generateSequential(count);
                        break;
                case 2: System.out.println("Enter maximum block number.");
                        int maxBlock = sc.nextInt();
                        sequence = WorkloadGenerator.generateRandom(count , maxBlock);
                        break;
                case 3: System.out.println("Enter unique block number.");
                        int uniqueBlocks = sc.nextInt();
                        if(uniqueBlocks <= 0){
                            throw new IllegalArgumentException("Number of unique block must be greator than zero.");
                        }
                        int [] blocks = new int[uniqueBlocks];
                        System.out.println("Enter unique blocks numbers:");
                        for(int i=0; i<uniqueBlocks; i++){
                            blocks[i] = sc.nextInt();
                        }
                        sequence = WorkloadGenerator.generateRepeated(count, blocks);
                        break;
                case 4: System.out.println("Enter maximum block number.");
                        int max = sc.nextInt();
                        System.out.println("Enter working set size.");
                        int workingSet = sc.nextInt();
                        sequence = WorkloadGenerator.generateLocalityBased(count, max, workingSet);
                        break;
                default: throw new IllegalArgumentException("Invalid workload choice.");
            }

            System.out.println("Generated workload:");
            for(int block  : sequence){
                System.out.println(block + " ");
            }
            System.out.println("\n");
            ComparisonRunner.compare(capacity, sequence);
        }
        catch(IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }
        finally{
            sc.close();
        }
    }
}