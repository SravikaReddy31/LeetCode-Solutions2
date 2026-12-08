class Solution {
    public int maxProduct(int[] arr) {
        /* int maxProd = arr[0];
        int minProd = arr[0];
        int result = arr[0];
        for(int i=1;i<arr.length;i++) {
            int x = arr[i];
            int a = x;
            int b = maxProd * x;
            int c = minProd * x;
            maxProd = Math.max(a, Math.max(b, c));
            minProd = Math.min(a, Math.min(b, c));
            result = Math.max(result, maxProd);
        }
        return result; */
        int prefix = 1;
        int suffix = 1;
        int result = arr[0];
        for(int i=0;i<arr.length;i++) {
            if(prefix == 0) prefix = 1;
            if(suffix == 0) suffix = 1;
            prefix *= arr[i];
            suffix *= arr[arr.length - 1 - i];
            result = Math.max(result, Math.max(prefix, suffix));
        }
        return result;
    }
}