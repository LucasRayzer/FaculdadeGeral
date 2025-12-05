package stack;

public class Lab01 {
    public static int calPoints(String[] operations) {

        Stack <Integer> stack = new LinkedStack<>();


        for(int i =0; i < operations.length; i++){
            if(operations[i].equals("C")){
                stack.pop();

            }else
            if(operations[i].equals("D")){
                stack.push(stack.top()*2);
            }else
            if(operations[i].equals("+")){
                int two = stack.pop();
                int one = stack.pop();
                int sum = one+two;
                stack.push(one);
                stack.push(two);
                stack.push(sum);
            }
            else{
                stack.push(Integer.parseInt(operations[i]));
            }
        }
        int total = 0;
        int size = stack.size();
        for(int p=0; p < size;p++){
            total+= stack.pop();
        }
        return total;
    }
    public static void main(String[] args) {

        String[] ops = {"5", "-2","4","C","D","9","+","+"};

        System.out.println(calPoints(ops));

        }
    }

