package ilovegambling;

import java.text.DecimalFormat;

public class Gambling {
    public void doGamble(int numFlips, int mTrials, double probHeads){
        System.out.println("Number of Flips\tTrials\tHead Prob.\tNumber of Heads");
        double average = 0;
        for(int i = 1; i <= mTrials; i++){
            int headCounter = 0;
            for(int j = 0; j < numFlips; j++){
                if(Math.random() < probHeads){
                    headCounter++;
                }
            }
            System.out.println(numFlips + "\t\t" + i + "\t" + probHeads + "\t\t" + headCounter);
            average += headCounter;
        }
        DecimalFormat df = new DecimalFormat("0.000");
        System.out.println("Average: " + df.format(average/mTrials) + "\n");
    }
}
