class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int n = tokens.length;
        int maxToken = n-1;
        int score = 0;
        for(int i = 0; i<= maxToken ; i++){
            if(power >= tokens[i]){
                score++;    // 0
                power -= tokens[i];     // 500
            }
            else if( score >=1 && i < maxToken){
                score --;       // 0
                power += tokens[maxToken];
                maxToken--;
                i --;
            }
        }
        return score;

        // int maxScore = 0;

        // int i = 0;
        // while(i <= maxToken){
        //     if(power >= tokens[i]){
        //         power -= tokens[i];
        //         score ++;
        //         maxScore = Math.max(maxScore, score);
        //         i++;
        //     }
        //     else if(score >= 1){
        //         score --;
        //         power  += tokens[maxToken];
        //         maxToken--;
        //     }
        //     else{
        //         return maxScore;
        //     }
        // }
        // return maxScore;
    }
}