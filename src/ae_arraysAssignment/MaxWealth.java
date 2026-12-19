package ae_arraysAssignment;

public class MaxWealth {
    public int maximumWealth(int[][] accounts) {
        int maxVal = 0;

        for(int i = 0; i < accounts.length; i++) {
            int sum = 0;

            for(int j = 0; j < accounts[i].length; j++) {
                sum += accounts[i][j];
            }

            if(sum > maxVal) {
                maxVal = sum;
            }
        }

        return maxVal;
    }
}
