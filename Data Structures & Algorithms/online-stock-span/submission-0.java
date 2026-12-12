class StockSpanner {
    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();


    public StockSpanner() {
        
    }
    
    public int next(int price) {
        int sum = 1;
         while(!s1.isEmpty() && price >= s1.peek()){
            sum+=s2.peek();
            s1.pop(); s2.pop();
         }
        s1.push(price);
        s2.push(sum);

         return sum;

    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */

 //100 80 80 20 30 