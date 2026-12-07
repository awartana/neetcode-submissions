class MinStack {
    Stack<Integer> stack;
    //Stack to store min value
    Stack<Integer> minstack;
    //Class me sirf variable banayenge


    public MinStack() { //-> Constructor
        //Constructor me variable initialize karenge
         //MinStack minstack=new MinStack(); -> This creates another MinStack object inside the constructor, which calls the constructor again, causing infinite recursion.
         this.stack=new Stack<>();
         this.minstack=new Stack<>();
         //Or we can write 
         /**
         class MinStack {
    Stack<Integer> st = new Stack<>();
    Stack<Integer> min = new Stack<>();

    public MinStack() {
    }**/
    }
    
    public void push(int val) {
        
        stack.push(val);
        if(minstack.isEmpty()){
            minstack.push(val);

        }
        else{
            if(val<=minstack.peek()){
                minstack.push(val);
            }
        }
        
         
        
        
    }
    
    public void pop() {
        if(stack.peek().equals(minstack.peek())){
            minstack.pop();
            
        }
        stack.pop();
        
        
    }
    
    public int top() {
       return  stack.peek();
        
    }
    
    public int getMin() {
       return minstack.peek();
        
    }
}
