class Node{
    int data;
    Node next;
    public Node(int data) {
        this.data = data;
        this.next = null;
    }  
}
class List{
    Node head;
     void insertAtBeginning(int data) {

        Node newNode = new Node(data);

        newNode.next = head;
        head = newNode;
    }
    void insertAtEnd(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;

    }
    void search(int data){
        Node temp = head;
        int position=0;
        while(temp != null){
            if(temp.data==data){
                System.out.println("The position is : "+position);
                return;
            }
            temp = temp.next;
            position++;
            
        }
        
        System.out.println(" Element not found ");


    }void delete(int data){
        if (head == null) {
            return;
        }
        if(head.data==data){
            head=head.next;
            return;
        }
        Node temp = head;
        while(temp.next!=null&&temp.next.data!=data){
            temp=temp.next;
        }if(temp.next!=null){
            temp.next=temp.next.next;
        }
        Display();
    }
    void Display(){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data+ " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    
}

public class LinkedList{
    public static void main(String[] args) {
        List list = new List();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtEnd(50);
        list.insertAtEnd(60);
        list.Display();
        list.search(50);
        list.delete(30);
        list.insertAtBeginning(59);
        list.Display();
       
    }
}