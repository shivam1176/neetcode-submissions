class MinStack {
    Stack<Integer> s = new Stack<>();
    Stack<Integer> smin = new Stack<>();


    public MinStack() {
        
    }
    
    public void push(int val) {
        s.push(val);
        if(smin.isEmpty() || val<=smin.peek()){
            smin.push(val);            
        }     
    }
    
    public void pop() {
         if (s.isEmpty()) return;
        int top = s.pop();
        if (top == smin.peek()) {
            smin.pop();
        }

        
        
    }
    
    public int top() {
        return s.peek();
        
    }
    
    public int getMin() {
        return smin.peek();
        
    }
}
