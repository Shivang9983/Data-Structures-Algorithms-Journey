class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        
        int minCost=Integer.MAX_VALUE;
        int currCost=0;
    
        for(int i=0;i<landStartTime.length;i++){

            for(int j=0;j<waterStartTime.length;j++){

                currCost=landStartTime[i]+landDuration[i];

                if(currCost>=waterStartTime[j]) currCost+=waterDuration[j];
                else currCost+=(waterStartTime[j]-currCost) + waterDuration[j];


                minCost=Math.min(minCost,currCost);

            }
        }


        for(int i=0;i<waterStartTime.length;i++){

            for(int j=0;j<landStartTime.length;j++){

                currCost=waterStartTime[i]+waterDuration[i];

                if(currCost>=landStartTime[j]) currCost+=landDuration[j];
                else currCost+=(landStartTime[j]-currCost) + landDuration[j];


                minCost=Math.min(minCost,currCost);

            }
        }        




        return minCost;
    }
}