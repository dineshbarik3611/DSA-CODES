import java.util.Scanner;
class Linkedlist{
    int data;
    Node next; 
   static Node top;
  void Node(int data){
   this.data=data;
   this.next=null;
}
static void push(int data){
     Node newnode=new Node(data);
     newnode.next=top;
     top=newnode;
}


static void pop(){
if (top == null) {
            System.out.println("stack is empty");
            return;
        }
        System.out.println(top.data+"popped from stack");
        top=top.next;
    }


 
static void display() {
        if (top == null) {
            System.out.println("stack is empty");
            return;
        }

        Node temp = top;
        System.out.println("stack elements:");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        
    }


public static void main(String args[]){
  
        Scanner sc = new Scanner(System.in);
        int choice, data;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. push");
            System.out.println("2. pop");
              System.out.println("3. Display");
            System.out.println("4. Exit");
           
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter data: ");
                    data = sc.nextInt();
                    push(data);
                    break;

                case 2:
                    pop();
                    break;
                case 3:
                   display();
                   break;
                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);

        sc.close();
    }
}