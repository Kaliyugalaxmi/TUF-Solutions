class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {
         HashMap<Integer,Integer> map=new HashMap<>();
         int[] temp=new int[nums.length];
        int count=nums.length/3;
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
            if(num>count){

            }
        }
        
        List<Integer> result = new ArrayList<>();

        for(int key : map.keySet()) {
            if(map.get(key) > count) {
                result.add(key);
            }
        }
        return result;
    }
}