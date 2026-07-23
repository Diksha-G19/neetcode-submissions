class Solution {
    public int[] plusOne(int[] digits) {
        
        int n = digits.length -1;

        int carry = 0;
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = n; i>=0; i--){
            if(digits[i] < 9 && i==n){
                arr.add(digits[i] + 1);
            }
            else if(digits[i] == 9 && i==n){
                arr.add(0);
                carry = 1;
            }
            else if(digits[i] < 9 && carry == 1){
                arr.add(digits[i] + 1);
                carry =0;
            }
            else if(digits[i] == 9 && carry == 1){
                arr.add(0);
                carry =1;
            }
            else arr.add(digits[i]);
        }
        if(carry == 1) arr.add(1);
        Collections.reverse(arr);
        int[] ans = new int[arr.size()];
        for(int i=0;i<arr.size();i++){
            ans[i]=arr.get(i);
        }
        return ans;
    }
}
