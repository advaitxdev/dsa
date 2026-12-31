class Solution {
    public int maxNumberOfBalloons(String text) {
        Map<Character, Integer> map = new HashMap<>();

        for(char c: text.toCharArray()){
            map.merge(c, 1, Integer::sum);
        }

        int res = map.getOrDefault('b', 0);
        res = Math.min(res, map.getOrDefault('a', 0));
        res = Math.min(res, map.getOrDefault('l', 0)/2);
        res = Math.min(res, map.getOrDefault('o', 0)/2);
        res = Math.min(res, map.getOrDefault('n', 0));

        return res;
    }
}