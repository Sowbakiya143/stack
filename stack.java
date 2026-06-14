import java.util.*;
import java.lang.*;
import java.io.*;
class stack{
    int top=-1;
    int[] st=new int[10];
    void push(int x){
        if(top>10) return;
        top=top+1;
        st[top]=x;
        
    }
    void pop(){
        if(top==-1) return;
        top=top-1;
    }
    int peek(){
        if(top==-1) return 0;
        return st[top];
    }
}
class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		stack s=new stack();
		s.push(10);
		s.push(20);
		System.out.println(s.peek());
		
		s.pop();
		
	System.out.println(s.peek());
	
		
		
		
		

	}
}