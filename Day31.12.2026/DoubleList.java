class Node{
    int data;
    Node prev;
    Node next;
    Node(int data){
        this.data=data;
        this.prev=null;
        this.next=null;
    }

}
class Double{
    Node head;
    Node tails;
    void begin(int data){
        Node newNode = new Node(data);
        if(head==null){
            head=tails=newNode;
            return;
        }
        head.prev=newNode;
        newNode.next=head;
        head=newNode;
    }
    void End(int data){
        Node newNode = new Node(data);
        if(head==null){
            head=tails=newNode;
            return;
        }
        tails.next=newNode;
        newNode.prev=tails;
        tails=newNode;

    }
    void search(int data){
        Node temp=head;
        int p=0;
        while(temp.next!=null){
            if(temp.data==data){
                System.out.println("Position found "+p+" : "+data);
            }
            p++;
            temp=temp.next;
        }
    }
    void delete(int data){
        if(head==null){
            System.out.println("the data is empty");
            return;
        }
        Node temp=head;
        while(temp.next!= null && temp.data!=data){
            temp=temp.next;
        }
        if(temp.next==null){
            System.out.println("Not found");
            return;
        }
        if(temp==head){
            temp=temp.next;
            
        }if(temp==tails){
            temp=temp.prev;
        }if(temp.prev!=null){
            temp.prev.next=temp.next;
        }if(temp.next!=null){
            temp.next.prev=temp.prev;
        }
         System.out.println("Deleted: " + data);
         disfor();
        
    }
    void disfor(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("NULL");
    }
    void disbac(){
        Node temp=tails;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.prev;
        }
        System.out.println("NULL");
    }


}
public class DoubleList {

    public static void main(String[] args) {
        Double lis=new Double();
        lis.End(20);
        lis.End(30);
        lis.End(40);
        lis.End(50);
        lis.begin(10);
        lis.disbac();
        lis.disfor();
        lis.search(10);
        lis.delete(40);
    }
}