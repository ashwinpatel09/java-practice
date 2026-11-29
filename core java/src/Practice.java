import java.util.* ;

class Node{
	int data;
	Node next;
	
	Node(int data){
		this.data = data;
		next = null;
	}
}

class LinkedList{
	Node head;	
	
	//printLinkedList
	 void printLinkedList(){
		  Node curr = head;		  
		  while(curr != null) {
			  System.out.print(curr.data + " ");
			  curr = curr.next;
		  }
		  System.out.println();
	}
	 //addLast
	 void add(int e){
		   Node temp = new Node(e);
		   if(head == null) {
			   head = temp;
		   }
		   else {
			   Node curr = head;
			   while(curr.next != null) {
				   curr = curr.next;
			   }
			   curr.next = temp;
		   }		   
	 }
	 
	 //addFirst
	 void addFirst(int e) {
		 Node temp = new Node(e);
		 
		 if(head == null) {
			 head = temp;
		 }
		 else {
			 temp.next = head;
			 head = temp;
		}
	 }
	 
	 //Add in between linkedlist
	 void add(int index , int element) {
		 if(index == 0) {
			 addFirst(element);
		 }
		 else {
			 Node temp = new Node(element);
			 Node curr = head ; 
			 int count = 0;
			 while(count < index-1) {
				 curr = curr.next;
				 count++;
			 }
			 temp.next = curr.next;
			 curr.next = temp;
		 }
	 }
	 
	 //AddAll Element of Array in Linked List
	 void addAll(int[] elements) {
		 for(int element : elements) {
			 add(element);
		 }
	 }
	 
	 //remove the first element
	 void removeFirst() {
		 if(head == null) {
		 }
		 else if(head.next == null) {
			 head = null;
		 }
		 else if(head.next != null) {
			 Node curr = head;
			 head = head.next;
			 curr.next = null;
		 }
	 }
	 
	 //remove last element
	 void removeLast() {
		 if(head == null) {
		 }
		 else if(head.next == null) {
			 head = null;
		 }
		 else if(head.next != null) {
			 Node curr = head;
			 while(curr.next.next != null) {
				 curr = curr.next;
			 }
			 curr.next = null;
		 }
	 }
	 
	 //find index
	 int findIndex(int e) {
		 Node curr = head;
		 int count = 0;
		 while(curr != null) {
			 if(curr.data == e) {
				 return count;
			 }else {
				 curr = curr.next;
				 count++;
			 }
		 }
		 return -1;
	 }
	 
}

class Practice{	
	public static void main(String[] args) {
			Scanner scan = new Scanner(System.in);	
			LinkedList ll = new LinkedList();
			ll.add(10);
			ll.add(20);
			ll.add(30); 
			ll.add(40); 
//			ll.add(2,25);
//			ll.add(0,5);
//			ll.addFirst(5);
//			ll.addFirst(50);
//			int[] arr = {1,2,3,4,5};
//			ll.addAll(arr);
			ll.printLinkedList();
			int idx = ll.findIndex(30);
			System.out.println(idx);
//			ll.removeFirst();
//			ll.removeLast();
//			ll.printLinkedList();
	}
}
