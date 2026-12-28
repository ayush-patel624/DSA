class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int res = 0;
        int cover = 0;
        int extra = -1;

        for (int i = 0; i < n; i++) {
            cover += diff[i];

            if (cover > 0 || i <= extra) continue;

            res++;

            int pos = Math.min(i + 1, n - 1);
            extra = Math.min(n - 1, pos + 1);
        }

        return res;
    }
}