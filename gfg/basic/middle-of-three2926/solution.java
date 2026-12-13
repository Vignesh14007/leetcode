class Solution {
    int middle(int a, int b, int c) {
        if (a < b) {
            if (b < c) return b;      // Changed '>' to '<'
            else if (a < c) return c;
            else return a;
        } else {
            if (a < c) return a;
            else if (b < c) return c; // Swapped b and c here
            else return b;            // Swapped c and b here
        }
    }
}
