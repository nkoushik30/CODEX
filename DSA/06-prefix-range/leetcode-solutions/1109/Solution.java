class Solution {
    public int[] corpFlightBookings(int[][] bookings,int n) {
        Delta updates=new Delta(n);
        for(int[] booking:bookings){if(booking.length!=3||booking[0]<1||booking[1]<booking[0]||booking[1]>n)throw new IllegalArgumentException();updates.add(booking[0]-1,booking[1],booking[2]);}
        long[] values=updates.materialize();int[] result=new int[n];for(int i=0;i<n;i++)result[i]=Math.toIntExact(values[i]);return result;
    }
    public static final class Delta {
        private final long[] difference;
        public Delta(int length) { if (length < 0) throw new IllegalArgumentException(); difference = new long[length]; }
        public void add(int left, int right, long delta) {
            java.util.Objects.checkFromToIndex(left, right, difference.length); if (left == right) return;
            long newLeft = Math.addExact(difference[left], delta);
            long newRight = right == difference.length ? 0 : Math.subtractExact(difference[right], delta);
            difference[left] = newLeft; if (right < difference.length) difference[right] = newRight;
        }
        public long[] materialize() {
            long[] values = new long[difference.length]; long running = 0;
            for (int i = 0; i < values.length; i++) values[i] = running = Math.addExact(running, difference[i]);
            return values;
        }
    }
}
