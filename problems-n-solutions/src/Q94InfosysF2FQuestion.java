public class Q94InfosysF2FQuestion {

    static int minCooldownTime(int[] racks) {
        int totalTime = 0;

        for (int i = 0; i < racks.length; i++) {
            if (racks[i] > 0) {
                int cooldown = racks[i];
                totalTime += cooldown;

                for (int j = i; j < racks.length && cooldown > 0; j++) {
                    int applied = Math.min(racks[j], cooldown);

                    racks[j] -= applied;
                    cooldown -= applied;
                }
            }
        }

        return totalTime;
    }

    public static void main(String[] args) {
        int[] racks = {2, 3, 8, 2};

        System.out.println(minCooldownTime(racks));
    }
}