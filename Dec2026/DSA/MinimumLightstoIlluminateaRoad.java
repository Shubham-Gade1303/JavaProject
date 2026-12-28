package Dec2026.DSA;

public class MinimumLightstoIlluminateaRoad{
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb ranges
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int coverage = 0;
        int next = 0;
        int ans = 0;

        // Step 2: Prefix sum + Greedy
        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            if (coverage == 0 && i >= next) {
                ans++;
                next = i + 3;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] lights = {0,0,0,0};

        MinimumLightstoIlluminateaRoad obj = new MinimumLightstoIlluminateaRoad();

        int result = obj.minLights(lights);

        System.out.println(result);

    }
}