import java.util.*;

public class StackB{
    public static void pushAtBottom(Stack<Integer>s,int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top=s.pop();
        pushAtBottom(s,data);
        s.push(top);
    }
    public static String reverseStr(String str){
        Stack<Character> s =new Stack<>();
        int indx=0;
        while(indx<str.length()){
            s.push(str.charAt(indx));
            indx++;

        }
        StringBuilder result=new StringBuilder("");
        while(!s.isEmpty()){
            char curr=s.pop();
            result.append(curr);
        }
        return result.toString();
    }

    public static void reverseStack(Stack<Integer> s){
        if(s.isEmpty()){
            return;
        }
        int top=s.pop();
        reverseStack(s);
        pushAtBottom(s,top);
    }

    public static void stockSpan(int stocks[],int span[]){
        Stack<Integer> s=new Stack<>();
        span[0]=1;
        s.push(0);

        for(int i=0;i<stocks.length;i++){
            int currPrice=stocks[i];
            while(!s.isEmpty()&& currPrice>stocks[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                span[i]=i+1;
            }else{
                int prevHigh=s.peek();
                span[i]=i-prevHigh;
            }
            s.push(i);
        }
    
    }
    public static boolean isValid(String str){
        Stack<Character> s= new Stack<>();

        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            //opening
            if(ch=='(' || ch=='{' || ch=='['){
                s.push(ch);
            }else{
                //closing   str=")))))))" when all closing it means that no opeming brackets so def they are not valid 
                if(s.isEmpty()){
                    return false;
                }
                if((s.peek()=='(' && ch==')')
                    || (s.peek()=='{' && ch=='}')
                    || (s.peek()=='[' && ch==']')){
                        s.pop();
                    }else{
                        return false;
                    }
            }
        }
        if(s.isEmpty()){
            return true;
        }else{
            return false;
        }
    }

    //duplicate paranthesis
    public static boolean isValidParanthesis(String str1){
        Stack<Character> s=new Stack<>();
        for(int i=0;i<str1.length();i++){
            char ch=str1.charAt(i);
            //opening, operators, operands 
            if(ch==')'){
                int count=0;
                while(s.peek()!='('){
                    s.pop();
                    count++;
                }
                if(count<1){
                    return true;
                }else{
                    s.pop();
                }
            }
            else{
                //opening condition
                s.push(ch);
            }           
        }
        return false;
    }

    //MAX AREA IN HISTOGRAM
    public static void maxArea(int height[]){
        int maxArea=0;
        int nsr[]=new int[height.length];
        int nsl[]=new int[height.length];
        //next smaller right
        Stack<Integer>s=new Stack<>();

        for(int i=height.length-1;i>=0;i--){
            while(!s.isEmpty() && height[s.peek()]>=height[i]){//coz here we are popping out the ele which are greater than heioght[i] and hence we would get the next smaller on right and after popping out we would get the next smallest left in stack 
                s.pop();
            }
            if(s.isEmpty()){
                nsr[i]=height.length;
            }else{
                nsr[i]=s.peek();
            }
            s.push(i);
        }
        //next smaller left
        s=new Stack<>();

        for(int i=0;i<height.length;i++){
            while(!s.isEmpty() && height[s.peek()]>=height[i]){//same reason
                s.pop();
            }
            if(s.isEmpty()){
                nsl[i]=-1;
            }else{
                nsl[i]=s.peek();
            }
            s.push(i);

            //current area :width= j-i-1 = nsr[i]-nsl[i]-1
            for(int j=0;j<height.length;j++){
                int ht=height[j];
                int width=nsr[j]-nsl[j]-1;
                int currArea=ht*width;
                maxArea=Math.max(currArea,maxArea);       
            }
            System.out.println("Max area in histogram= "+maxArea);
        }}

    public static void printStack(Stack<Integer>s){
        while(!s.isEmpty()){
            System.out.println(s.pop());
        }
    }
    public static void main(String args[]){
        //  Stack<Integer>s=new Stack<>();
        // // s.push(1);
        // // s.push(2);
        // // s.push(3);

        // // pushAtBottom(s,4);
        // // while(!s.isEmpty()){
        // //     System.out.println(s.pop());
        // // }
        // // String str="hello";
        // // String result=reverseStr(str);
        // // System.out.println(result);
        // s.push(1);
        // s.push(2);
        // s.push(3);

        // //printStack(s);
        // reverseStack(s);
        // printStack(s);
        int stocks[]={100,80,60,70,60,85,100};
        int span[]=new int[stocks.length];
        stockSpan(stocks,span);

        for(int i=0;i<span.length;i++){
            System.out.println(span[i]+" ");
        }

        //NEXT GREATER ELEMENT
        int arr[]={6,8,0,1,3};
        Stack<Integer> s =new Stack<>();
        int nxtGreater[]=new int [arr.length];

        for(int i=arr.length-1; i>=0; i--){
            //1) while loop
            while(!s.isEmpty() && arr[s.peek()]<=arr[i]){
                s.pop();
            }

            //2) if-else 
            if(s.isEmpty()){
                nxtGreater[i]=-1;
            }else{
                nxtGreater[i]=arr[s.peek()];
            }

            //3)push in stack
            s.push(i);
        }
        for(int i=0 ;i<nxtGreater.length;i++){
            System.out.print(nxtGreater[i]+" ");
        }
        System.out.println();


        //valid paranthesis
        String str="({})[]";
        System.out.println(isValid(str));


        //duplicate paranthesis

        String str1="((a+b))";// true coz  has duplicate
        String str2="(a-b)";//false coz no duplicate
        System.out.println(isValidParanthesis(str1));

        //max height in histogram
        int height[]={2,1,5,6,2,3};
        maxArea(height);

    }
}
    

