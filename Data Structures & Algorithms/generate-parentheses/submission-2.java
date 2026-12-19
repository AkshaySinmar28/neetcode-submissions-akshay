class Solution {
    List<String> res = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        char[] path = new char[2 * n];
        dfs(0, 0, 0, n, path);
        return res;
    }

    void dfs(int idx, int open, int close, int n, char[] path) {
        if (idx == 2 * n) {
            res.add(new String(path));
            return;
        }

        if (open < n) {
            path[idx] = '(';
            dfs(idx + 1, open + 1, close, n, path);
        }

        if (close < open) {
            path[idx] = ')';
            dfs(idx + 1, open, close + 1, n, path);
        }
    }
}
