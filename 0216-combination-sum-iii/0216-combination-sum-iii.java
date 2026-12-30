class Solution {

    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        find(1, n, k, new ArrayList<>(), ans);
        return ans;
    }

    static void find(int index, int n, int k,
                     List<Integer> list, List<List<Integer>> ans) {

        if (n == 0 && k == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }
        if (n < 0 || k == 0) {
            return;
        }
        for (int i = index; i <= 9; i++) {
            if (i > n) {
                break;
            }
            list.add(i);
            find(i + 1, n - i, k - 1, list, ans);
            list.remove(list.size() - 1);
        }
    }
}