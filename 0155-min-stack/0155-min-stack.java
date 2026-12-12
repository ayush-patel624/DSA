
class MinStack {

    Stack<Long> st;
    long min;

    public MinStack() {
        st = new Stack<>();
    }

    public void push(int value) {
        long val = value;

        if(st.isEmpty()) {
            st.push(val);
            min = val;
        } else if(val >= min) {
            st.push(val);
        } else {
            st.push(2 * val - min);
            min = val;
        }
    }

    public void pop() {
        long top = st.pop();

        if(top < min) {
            min = 2 * min - top;
        }
    }

    public int top() {
        long top = st.peek();

        if(top > min) return (int)top;
        return (int)min;
    }

    public int getMin() {
        return (int)min;
    }
}
