class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>freq=new HashMap<>();
        for(int i : nums){
            freq.put(i,freq.getOrDefault(i,0)+1);
        }
        //max heap
        PriorityQueue<Integer>pq=new PriorityQueue<>(
                (a,b)-> freq.get(b)- freq.get(a) //for des queue
        );
        for(int num : freq.keySet()){
            pq.add(num);
        }
        int[]ans=new int[k];
        for(int i=0;i<k;i++){
            ans[i]=pq.poll();
        }
        return ans;    
    }
}
