class Solution {
    public int minCost(int[][] costs) {

        /*
        1) Problem Explanation/Description:
            -> Reading the grid:
                -> Input: cost = [[17,2,17],[16,16,5],[14,3,19]]
                -> Grid:
                              Red   Blue  Green
                    House 0: [17]  [ 2]  [17]
                    House 1: [16]  [16]  [ 5]
                    House 2: [14]  [ 3]  [19]
                    costs[0][0] = House 0, Red with cost 17
                    costs[0][1] = House 0, Blue with cost 2
                    costs[0][2] = House 0, Green with cost 17
                    -> tell us the cost of color but we can choose any color we want
                    -> 10 because:
                        -> Paint House 0 Blue = 2
                        -> Paint House 1 Green = 5
                        -> Paint House 2 Blue = 3
                        -> we pick the color that costs the 
            -> Sentence 1: "The cost of painting each house with a certain color is different"
                -> It means that each house has its own unique set of costs - meaning the cost to pain House
                -> 0 red isn't necessarily the same as painting House 1 red. The pricing varies per house
            -> Sentence 2: "No two adjacent houses can have the same color"
                -> adjacent = house[i],house[i+1]
        2) Notecard Intuition and Pseudocode
            -> Key Insight (Dynamic Programming)
                -> 1) What do we need to track?
                    -> at each house, we need to know: "What is the cheapest total cost to reach this house,
                    ending in each color?"
                    -> dp[i] = represents the min cost to paint up to current house using color i
                    -> Need array of size 3 to track the minimum cost of each color choice:
                    -> int[] dp = new int[3]
                        -> dp[0] = min cost to paint up to current house, ending in Red
                        -> dp[1] = min cost to paint up to current house, ending in Blue
                        -> dp[2] = min cost to paint up to current house, ending in Green
                -> 2) Base Case (House 0)
                    -> for the very first house, there is no previous house to worry about. Cost is just
                    -> whatever it costs to paint House 0
                    -> int[] dp = costs[0].clone();
                        -> dp[0] = 17
                        -> dp[1] = 2
                        -> dp[2] = 17
                    
                -> 3) Optimal Substructure
                    -> for every house after House 0, ask:
                        -> If I paint this house Red, what is the cheapest I could have painted all previous
                        -> houses?
                        -> Since the previous house cannot be Red, you take the min of Blue and Green from the 
                        -> previous house
                        -> newDp[0] = costs[house][0] + Math.min(dp[1],dp[2])

        3) Full Code Trace:

        ### Initial Setup
```
n = 3
costs = [[17,2,17],[16,16,5],[14,3,19]]

dp = costs[0].clone()
dp = [17, 2, 17]
//     R   B   G
```

---

### Iteration 1: house = 1
```
costs[1] = [16, 16, 5]
current dp (from House 0) = [17, 2, 17]
```
Calculating each color:
```
newDp[0] (Red)   = costs[1][0] + min(dp[1], dp[2])
                 = 16 + min(2, 17)
                 = 16 + 2
                 = 18

newDp[1] (Blue)  = costs[1][1] + min(dp[0], dp[2])
                 = 16 + min(17, 17)
                 = 16 + 17
                 = 33

newDp[2] (Green) = costs[1][2] + min(dp[0], dp[1])
                 = 5 + min(17, 2)
                 = 5 + 2
                 = 7
```
```
dp = newDp = [18, 33, 7]
//             R   B   G
```
This means:
```
Cheapest way to reach House 1 ending in Red   = 18
Cheapest way to reach House 1 ending in Blue  = 33
Cheapest way to reach House 1 ending in Green =  7  ← best so far
```

---

### Iteration 2: house = 2
```
costs[2] = [14, 3, 19]
current dp (from House 1) = [18, 33, 7]
```
Calculating each color:
```
newDp[0] (Red)   = costs[2][0] + min(dp[1], dp[2])
                 = 14 + min(33, 7)
                 = 14 + 7
                 = 21

newDp[1] (Blue)  = costs[2][1] + min(dp[0], dp[2])
                 = 3 + min(18, 7)
                 = 3 + 7
                 = 10

newDp[2] (Green) = costs[2][2] + min(dp[0], dp[1])
                 = 19 + min(18, 33)
                 = 19 + 18
                 = 37
```
```
dp = newDp = [21, 10, 37]
//             R   B   G
```
This means:
```
Cheapest way to paint all 3 houses ending in Red   = 21
Cheapest way to paint all 3 houses ending in Blue  = 10  ← winner!
Cheapest way to paint all 3 houses ending in Green = 37
```

---

### Return Statement
```
return Math.min(dp[0], Math.min(dp[1], dp[2]))
     = Math.min(21, Math.min(10, 37))
     = Math.min(21, 10)
     = 10 ✅
```

---

### The Winning Path Traced Backwards
```
House 2 → Blue  (cost 3,  running total = 10)
House 1 → Green (cost 5,  running total =  7)
House 0 → Blue  (cost 2,  running total =  2)

2 + 5 + 3 = 10 ✅
```

No two adjacent houses share a color:
```
House 0: Blue
House 1: Green ← different from Blue ✅
House 2: Blue  ← different from Green ✅


        */

        int n = costs.length;

        // dp[i] represents the min cost to paint up to current house using color i
        // 0 = Red, 1 = Blue, 2 = Green
        int[] dp = costs[0].clone(); // Base case: first house has no previous constraint
        // will start at house 1 
        for (int house = 1; house < n; house++) {
            int[] newDp = new int[3];

            // For each color, add the cheapest option from the previous house
            // (excluding the same color)
            newDp[0] = costs[house][0] + Math.min(dp[1], dp[2]); // Red
            newDp[1] = costs[house][1] + Math.min(dp[0], dp[2]); // Blue
            newDp[2] = costs[house][2] + Math.min(dp[0], dp[1]); // Green

            dp = newDp;
        }

        // The answer is the minimum cost after painting all houses
        return Math.min(dp[0], Math.min(dp[1], dp[2]));
        
    }
}
