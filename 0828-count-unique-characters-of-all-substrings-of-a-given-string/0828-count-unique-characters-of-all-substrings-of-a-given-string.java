class Solution {
    public int uniqueLetterString(String s) {
        int n = s.length();
        List<Integer>[] pos = new ArrayList[26];
        for (int c = 0; c < 26; c++) {
            pos[c] = new ArrayList<>();
            pos[c].add(-1); // left virtual boundary
        }

        for (int i = 0; i < n; i++) {
            pos[s.charAt(i) - 'A'].add(i);
        }

        int ans = 0;
        for (int c = 0; c < 26; c++) {
            pos[c].add(n); // right virtual boundary
            List<Integer> list = pos[c];
            for (int k = 1; k < list.size() - 1; k++) {
                int prev = list.get(k - 1);
                int curr = list.get(k);
                int next = list.get(k + 1);
                ans += (curr - prev) * (next - curr);
            }
        }
        return ans;
    }
}