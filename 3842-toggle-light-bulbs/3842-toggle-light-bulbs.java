class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] c=new int[101];
        for(int i=0;i<bulbs.size();i++){
            c[bulbs.get(i)]++;
        }
    List<Integer> ans=new ArrayList<>();
    for(int i=1;i<=100;i++){
        if(c[i]%2==1){
            ans.add(i);
        }
    }
    return ans;
    }
}