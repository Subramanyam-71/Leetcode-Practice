import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        // Store ON/OFF status of 100 bulbs
        boolean[] on = new boolean[101];

        // Traverse the given bulbs
        for (int i = 0; i < bulbs.size(); i++) {

            int num = bulbs.get(i); // Current bulb number

            // Toggle bulb: ON becomes OFF, OFF becomes ON
            on[num] = !on[num];
        }

        // Store bulbs that remain ON
        List<Integer> result = new ArrayList<>();

        // Check bulbs from 1 to 100 (ascending order)
        for (int i = 1; i <= 100; i++) {

            if (on[i]) {
                result.add(i); // Add ON bulb
            }
        }

        return result;
    }
}