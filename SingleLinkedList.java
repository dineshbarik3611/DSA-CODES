import java.util.Scanner;
class Node {
       int data;
       Node next;

       Node(int data)
       {

        this.data = data;
        this.next = next;
       }
       }
public class SingleLinkedList{

        static Node head = null;

        // Insert From Beginning
        static void InsertAtBeginning(int data)
        {

            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
            System.out.println("Element Inserted...");
        } 
        // Insert From End
        static void InsertAtEnd(int data)
        {
            Node newNode = new Node(data);
            if (head ==null){
                head = newNode;
            }
            Node temp = head;
           while(temp.next != null){
                temp = temp.next;
           }
            temp.next = newNode;
            }
            //Traversal
            static void Traversal(){
                if(head == null){
                    System.out.println("List is Empty");
                }
                Node temp = head;
                while(temp !=null){
                    System.out.println(temp.data + "->");
                    temp=temp.next;
                }
            }

            // Delete from Beginning
            static void DeleteFromBeginning(int data){
                if(head == null){
                    System.out.println("Empty Link List");
                }
                else{
                    System.out.println(head.data +"deleted");
                    head = head.next;

                }
            }

            // Delete from end

            void DeleteFromEnd(){
                if(head == null){
                    System.out.println("List is empty");
                    return;
                }
                if(head.next == null){
                    System.out.println(head.data+"deleted");
                    head = null;
                    return;
                }
                Node temp = head;
                while(temp.next.next != null){
                    temp = temp.next;
                }
                System.out.println(temp.next.data + "deleted");
                temp.next = null;
            }
        public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
           int choice, value;

            do{

                System.out.println("\n Single linked list Menu");
                System.out.println("1. Insert from Beginning");
                System.out.println("2. Insert from End");
                System.out.println("3. Traversal");
                System.out.println("4. Exit....");
                System.out.println("Enter Your choice:- ");
                choice = sc.nextInt();

                switch(choice){

                    case 1 :
                        System.out.println("Enter element:- ");
                        value = sc.nextInt();
                        InsertAtBeginning(value);
                        break;

                    case 2 :
                        System.out.println("Enter element:- ");
                        value = sc.nextInt();
                        InsertAtEnd(value);
                        break;
                    case 3 :
                        Traversal();
                        break;


                    case 4:
                        System.out.println("Exit....");
                    break;

                    default:
                        System.out.println("invaild Entry!!!!");

                }


            }while(choice !=0);
            
    sc.close();

           
        }
       }