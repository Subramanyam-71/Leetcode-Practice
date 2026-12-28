class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;

        
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                // Find left and right coverage
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++; // Light starts here
                diff[right + 1]--; // Light ends after right
            }
        }

        int count = 0; // Number of additional bulbs
        int active = 0; // Existing bulbs covering current index
        int coveredUntil = -1; // Farthest index covered by new bulbs

        // Step 2: Traverse road from left to right
        for (int i = 0; i < n; i++) {

            active += diff[i]; // Update existing light coverage

            // If position is dark
            if (active == 0 && i > coveredUntil) {

                count++; // Install a new bulb

                // Install at i+1 if possible
                int pos = Math.min(i + 1, n - 1);

                // New bulb covers up to pos+1
                coveredUntil = Math.min(n - 1, pos + 1);
            }
        }

        // Return minimum additional bulbs
        return count;
    }
}