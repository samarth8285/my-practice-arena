// Pattern: Math
// Time: O(log n) where n is the input number, Space: O(1)

class Solution {
    public int numberOfSteps(int num) {
        int numberOfStepsTaken = 0, temp = num;

        while (temp != 0){
            if (temp % 2 == 0) {
                temp /= 2;
                numberOfStepsTaken += 1;
            } else{
                temp -= 1;
                numberOfStepsTaken += 1;
            }
        }

        return numberOfStepsTaken;
    }
}