
import java.util.*;
class Stack{
        int size;
        int [] arr;
        int first;
    public Stack(int size) {
        this.size=size;
       arr = new int[this.size];
        first=-1;
    }
    void push(int input ){
        if(first==this.size-1){
            System.out.println("Stack is Overflow");
        }else{
            arr[++first]=input;
            System.out.println(input);
        }
    }
    int  pop(){
        if(first==-1){
            System.out.println("Stack is empty");
        }else{
             System.out.println(arr[first]+" Popped");
            first--;
        }
        return first;
    }
      void peek(){
           if(first!=-1) {
            System.out.println("Top element is : "+arr[first]);
           }else{
          System.out.println("Stack is empty");
           }
        }
        void display(){
                if (first == -1) {
        System.out.println("Stack is empty");
    } else {
        for (int i = first; i >= 0; i--) {
            System.out.println(arr[i]);
        }
        }
    
}
}

public class StackExample {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Please Enter the Stack Size:");
    int stackSize=sc.nextInt();
    Stack s=new Stack(stackSize);
    int options;
   do{
    System.out.println("\nSelect Options:");
    System.out.println("Press 1--> Push:");
    System.out.println("Press 2--> Pop:");
    System.out.println("Press 3--> Peek");
    System.out.println("Press 4--> Display Values");
    System.out.println("Press 5--> Exit No More Operations");
     options=sc.nextInt();
    switch(options){
        case 1->{
                System.out.println("Enter the Push value: ");
                int value=sc.nextInt();
                      s.push(value);
        }
        case 2->s.pop();
        case 3-> s.peek();
        case 4-> s.display();
        case 5-> System.out.println(" Exit.! Thank you");
        
        default->System.out.println("Invalid Input");
}
}
  while (options!=5);
}
}