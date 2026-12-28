class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] maxReach = new int[n];
        Arrays.fill(maxReach, -1);

       
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                maxReach[left] = Math.max(maxReach[left], right);
            }
        }

        int newLights = 0;
        int currentReach = -1;
        int i = 0;

        while (i < n) {
            
            if (maxReach[i] != -1) {
                currentReach = Math.max(currentReach, maxReach[i]);
            }

            if (i <= currentReach) {
                i++;
            } else {
               
                newLights++;
               
                for (int k = i + 1; k <= Math.min(n - 1, i + 2); k++) {
                    if (maxReach[k] != -1) {
                        currentReach = Math.max(currentReach, maxReach[k]);
                    }
                }
                i += 3;
            }
        }

        return newLights;
    }
}
