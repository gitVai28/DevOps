class Node {
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class singlyLinkedList{
    Node head;
    singlyLinkedList(){
        head = null;
    }

    public void insertAtBeginning(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            System.out.println("head is created");
            return;
        }
        newNode.next = head;
        head = newNode;
        System.out.println("inserted at the beigning");
        return;
    }
    public void insertAtEnd(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            System.out.println("list was empty");
            return;
        }
        // we are using current because we can not looes head 
        Node current = head;
        while(current.next != null){
            current = current.next;
        }
        current.next = newNode;
        System.out.println("inserted at the end");
        return;
    }
    //insert at any spesific position
    public void insertAtPosition(int idx, int data){
        if(idx == 0){
            insertAtBeginning(data);
            return;
        }
        Node newNode = new Node(data);
        Node current = head;
        int i = 1;
        while(current != null && i != idx){
            current = current.next;
            i++;
        }
        newNode.next = current.next;
        current.next = newNode;
        System.out.println("inserted at position " + idx);
        return;
    }
    //delete node from the bigining
    public void deleteFromBigining(){
        if(head == null){
            System.out.println("list is empty");
            return ;
        }
        System.out.println(head.data + " is deleted from begining");
        head = head.next;
        return;
    }
    //delete from the end 
    public void deleteFromEnd(){
        if(head == null){
            System.out.println("list is empty");
            return;
        }
        Node current = head;
        while(current.next.next != null){
            current = current.next;

        }
        current.next = null;
        return;
    }
    // delete node at specifed position
    public void deleteAtPosition(int idx){
        if(idx == 0){
            deleteFromBigining();
            return;
        }
        Node current = head;
        int i = 1;
        while(current.next != null && i != idx){
            current = current.next;
            i++;
        }
        current.next = current.next.next;
        return;
    }
    //delete specific node
    public void deleteSpecificNode(int data){
        if(head.data == data){
            deleteFromBigining();
        }
        Node current = head;
        while(current.next != null && current.next.data != data){
            current = current.next;
        }
        current.next = current.next.next;
        return;
    }
    //update at specific position
    public void updateAtPosition(int idx, int newData){
        Node current = head;
        int i = 0;
        while(current.next != null && i != idx){
            current = current.next;
            i++;
        }
        current.data = newData;
        return;
    }
    //update specific node
    public void updateSpecificNode(int newData,int data){
        
        Node current = head;
        while(current.next != null && current.next.data != data){
            current = current.next;
        }
        current.next.data = newData;
        return;
    }

    public void display(){
        Node current = head;
        while(current != null){
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
        return;
    }
}
class LinkedList{
    public static void main(String[] args) {
        

    }
}















































// class Node{
//     String name;
//     String details;
//     Node next;
//     Node(String name,String details){
//         this.name = name;
//         this.details = details;
//         this.next = null;
//     }
    
// }
// class SingleLL{
//     Node head;
//     SingleLL(){
//         head = null;
//     }
//     //adding first customer
//     void addFirstCutomer(String name, String details){
//         head = new Node(name, details);
//     }
//     //add customers
//     void addCustomers(String name, String details){
//         Node newNode = new Node(name, details);
//         if(head == null){
//             head = newNode;
//         }else{
//             Node current = head;

//             while(current.next != null){
//                 current = current.next;
//             }
//             current.next = newNode;
//         }
//     }
//     //add vip customers
//     void addVipCustomers(String name, String details){
//         Node newNode = new Node(name, details);
//         newNode.next = head;
//         head = newNode;
//     }
//     //removeing customer
//     void removeCustomer(String name){
//         if(head == null){
//             return;
//         }
//         if(head.name.equals(name)){
//             head = head.next;
//             return;
//         }
//         Node current = head;
//         while(current.next != null && !current.next.name.equals(name)){
//             current = current.next;
//         }
//         if(current.next != null ){
//             current.next = current.next.next;
//         }
//     }
//     //update customer
//     void updateCustomer(String name, String newDetails){
//         if(head == null){
//             return;  
//         }
//         Node current = head;
//         while(current != null){
//             if(current.name.equals(name)){
//                 current.details = newDetails;
//                 return;
//             }
//             current = current.next;
//         }
//     }
//     //to print list
//     void printList() {
//         Node temp = head;
//         while (temp != null) {
//             System.out.println("Name: " + temp.name + ", Details: " + temp.details);
//             temp = temp.next;
//         }
//     }

// }

// class LinkedList{
//     public static void main(String[] args) {
//         SingleLL waitList = new SingleLL();
//         waitList.addFirstCutomer("vaishnavi","we want to book table for 2 people");
//         waitList.addCustomers("sai chavan","we want to book 5 tables for 10 people");
//         waitList.addCustomers("Pruthivi chavan","party for 10 people");
//         waitList.printList();
//         waitList.removeCustomer("Pruthivi chavan");
//         waitList.printList();
//         waitList.updateCustomer("sai chavan", "Birthday party for 100 people");
//         waitList.printList();
//         waitList.addVipCustomers("samarth","party for 10 people");
//         waitList.printList();
//     }
// }