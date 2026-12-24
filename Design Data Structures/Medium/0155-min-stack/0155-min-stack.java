class node {
    int data;
    node next;
    int min;
    node(int data,int min) {
        this.data = data;
        this.min=min;
        this.next = null;
    }
}

class MinStack {
    node top;
    int currentMin;

    public MinStack() {
    }

    public void push(int value) {
        currentMin=(top==null)?value:Math.min(value,top.min);
        node newnode=new node(value,currentMin);
        if(top==null){
            top=newnode;
            return;
        }
        newnode.next=top;
        top=newnode;
    }

    public void pop() {
        if(top==null){
            return ;
        }
        top=top.next;
    }

    public int top() {
        return top.data;
    }

    public int getMin() {
        return top.min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */
