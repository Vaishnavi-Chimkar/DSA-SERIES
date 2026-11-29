class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0 ; i < heights.length ; i++){
            map.put(heights[i],i);
        }

        Arrays.sort(heights);
        int n = names.length;

        String ans[] = new String[names.length];
        for(int i = 0 ; i < names.length ; i++){
            int ht = heights[n-i-1];
            int idx = map.get(ht);
            ans[i] = names[idx];
        }

        return ans;
    }
}