class MinStack {
    private int[] arr;
    private int top;
    private int[] min;
    public MinStack() {
        arr = new int[30000];
        top = -1;
        min = new int[30000];
    }

    public void push(int val) {
        if (top < arr.length - 1) {
            top++;
            arr[top] = val;
            if (top == 0) {
                min[top] = val;
            } else {
                min[top] = Math.min(val, min[top - 1]);
            }
        }
    }

    public void pop() {
        top--;
    }

    public int top() {
        return arr[top];
    }

    public int getMin() {
        return min[top];
    }
}
