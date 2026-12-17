package collection.internalimp;

class Node{
	
	int data;
	Node next;
	
	public Node(int data) {
		// TODO Auto-generated constructor stub
		this.data = data;
		next=null;
	}
	
}
public class LinkedListImp {
	
	Node head;
	Node tail;
	

	LinkedListImp(){
		
		head=null;
		
	}
	public void add(int data) {
		Node node = new Node(data);
		if (head == null)
			head = node;
		else {
			Node current = head;
			while(current.next != null) {
				current = current.next;
			}
			current.next= node;
		}
		
		
		
	}
	
public void remove(int data) {
		
		if(head==null) {
			System.out.println("List is empty");
			return;
		}
		
		if(head.data == data) {
			head = head.next;
			return;
		}
		Node current = head;
		while(current != null && current.next!=null) {
			if (current.next.data == data) {
				current.next = current.next.next;
				return;
				
			}
			current = current.next;
		}
		System.out.println("Data not found");
		
	}
	
	 public void printList() {
	        if (head == null) {
	            System.out.println("List is empty.");
	            return;
	        }
	        Node current = head;
	        while (current != null) {
	            System.out.print(current.data + " ");
	            current = current.next;
	        }
	        System.out.println();
	    }

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedListImp LLImp = new LinkedListImp();
		LLImp.add(1);
		LLImp.add(2);
		LLImp.add(45);
		LLImp.add(98);
		LLImp.add(102);
		LLImp.printList();
		LLImp.remove(1);
		LLImp.printList();
	}

}
