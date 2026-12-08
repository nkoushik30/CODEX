package handbook.runtime;

public final class WorkloadProbe {
    private WorkloadProbe() {
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            long checksum = 0;
            for (int value = 0; value < 200_000; value++) {
                checksum += mix(value);
            }
            System.out.println("checksum=" + checksum);
        } else if (args.length == 1 && args[0].equals("allocate")) {
            allocationBurst();
        } else {
            System.err.println("Usage: WorkloadProbe [allocate]");
            System.exit(2);
        }
    }

    static int mix(int value) {
        return (value * 31) & 1023;
    }

    private static void allocationBurst() {
        byte[][] retained = new byte[64][];
        for (int index = 0; index < 40_000; index++) {
            byte[] block = new byte[4096];
            block[0] = (byte) (index & 63);
            retained[index % retained.length] = block;
        }
        int checksum = 0;
        for (byte[] block : retained) {
            checksum += block[0];
        }
        System.out.println("retained_blocks=" + retained.length + " checksum=" + checksum);
    }
}
