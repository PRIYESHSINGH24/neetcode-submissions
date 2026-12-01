class Solution {
    public int minimizeXor(int num1, int num2) {
        int k=Integer.bitCount(num2);
        int x=0;

        for(int i=31;i>=0&&k>0;i--){
            if((num1&(1<<i))!=0){
                x=x|(1<<i);
                k--;
            }
        }
        for(int i=0;i<=31&&k>0;i++){
            if((x&(1<<i))==0){
                x=x|(1<<i);
                k--;
            }
        }
        return x;
    }
}


// class trie{
//     trie[] children = new trie[2];
// }

// class Solution {
//     public int findMaximumXOR(int[] nums) {
//         trie root= new trie();
//         for(int n:nums){
//             add(n,root);
//         }
//         int max=0;
//         for(int n:nums){
//             max=Math.max(max,getxor(n,root));
//         }
//         return max;
//     }
//     int getxor(int val,trie root){
//         trie temp=root;
//         int xor=0;
//         for(int i=31;i>=0;i--){
//             int bit=(val>>i)&1;
//             int opposite=1-bit;
//             if(temp.children[opposite]!=null){
//                 xor=xor|(1<<i);
//                 temp=temp.children[opposite];
//             }else{
//                 temp=temp.children[bit];
//             }
//         }
//         return xor;
//     }
//     void add(int val,trie node){
//         trie temp=node;
//         for(int i=31;i>=0;i--){
//             int bit=(val>>i)&1;
//             if(temp.children[bit]==null){
//                 temp.children[bit]=new trie();
//             }
//             temp=temp.children[bit];
//         }
//     }
// }
