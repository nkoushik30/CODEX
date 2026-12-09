import java.util.*;
class Solution {
    public int[] asteroidCollision(int[] asteroids) {return h_asteroids(asteroids);}
    public static int[] h_asteroids(int[] input) {
        for (int value : input) if (value == 0) throw new IllegalArgumentException("zero asteroid");
        int[] survivors = new int[input.length]; int size = 0;
        for (int value : input) {
            boolean alive = true;
            while (alive && value < 0 && size > 0 && survivors[size - 1] > 0) {
                long right = survivors[size - 1], left = -(long) value;
                if (right <= left) size--;
                if (right >= left) alive = false;
            }
            if (alive) survivors[size++] = value;
        }
        return Arrays.copyOf(survivors, size);
    }
}
