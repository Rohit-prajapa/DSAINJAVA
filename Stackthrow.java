class StackOverflow extends Exception {
    public String toString() {
        return "Stack is full";
    }
}

class StackUnderflow extends Exception {
    public String toString() {
        return "Stack is empty";
    }
}

class Stack {
    private int size;
    private int top = -1;
    private int s[];

    public Stack(int sz) {
        size = sz;
        s = new int[sz];
    }

    public void push(int x) throws StackOverflow {
        if (top == size - 1)
            throw new StackOverflow();

        top++;
        s[top] = x;
    }

    public int pop() throws StackUnderflow {
        int x;

        if (top == -1)
            throw new StackUnderflow();

        x = s[top];
        top--;
        return x;
    }
}

public class Stackthrow {
    public static void main(String[] args) {

        Stack st = new Stack(2);

        try {
            st.push(10);
            st.push(20);
            st.push(30);   // will cause overflow
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}