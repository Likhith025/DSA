class LL{
    class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    Node head;

    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }

        Node curr = head;
        while(curr.next !=null){
            curr = curr.next;
        }
        curr.next = newNode;
    }

    public void printList(){
        Node currNode = head;
        while( currNode != null){
            System.out.print(currNode.data +"->");
            currNode = currNode.next;
        }
        System.out.println("null");
    }

    public void middleofList(){
        Node slow = head;
        Node fast = head;

        while(fast !=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println("The Middle One is:"+slow.data);

    }

    public void count(){
        Node curr = head;
        int count =0;
        while(curr !=null){
            count++;
            curr=curr.next;
        }
        System.out.println(count);
    }
    public static void main(String[] args) {
        LL list = new LL();
        list.addFirst(3);
        list.addFirst(4);
        list.addLast(6);
        list.printList();
        list.middleofList();
        list.count();
    }
}