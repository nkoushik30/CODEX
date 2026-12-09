import java.util.*;
class Solution {
    // Judge tokens permit signed integer literals; the chapter's infix grammar does not.
    public int evalRPN(String[] tokens) {
        ArrayDeque<Long> stack=new ArrayDeque<>();
        for(String token:tokens) {
            if(token.length()==1&&"+-*/".contains(token)) {
                if(stack.size()<2)throw new IllegalArgumentException("missing operand");
                long right=stack.pop(),left=stack.pop();
                long value=switch(token) {
                    case "+" -> Math.addExact(left,right);
                    case "-" -> Math.subtractExact(left,right);
                    case "*" -> Math.multiplyExact(left,right);
                    default -> {if(left==Long.MIN_VALUE&&right==-1)throw new ArithmeticException("division overflow");yield left/right;}
                };
                stack.push(value);
            } else stack.push((long)Integer.parseInt(token));
        }
        if(stack.size()!=1)throw new IllegalArgumentException("extra/missing operand");
        return Math.toIntExact(stack.pop());
    }
}
