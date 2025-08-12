package com.c;

class Node {
	int data;
	Node next;

	Node(int data) {
		this.data = data;
	}
}

public class DeleteNthFromEnd {

	public static Node deleteFromEnd(Node head, int n) {
		Node dummy = new Node(0);
		dummy.next = head;
		Node first = dummy;
		Node second = dummy;

		// Move first pointer n+1 steps ahead
		for (int i = 0; i <= n; i++) {
			if (first == null)
				return head; // if n > length
			first = first.next;
		}

		// Move both until first reaches the end
		while (first != null) {
			first = first.next;
			second = second.next;
		}

		// Remove nth node
		second.next = second.next.next;

		return dummy.next;
	}

	public static void printList(Node head) {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		System.out.println();
	}

	public static void main(String[] args) {
		// Creating linked list: 1 -> 2 -> 3 -> 4 -> 5
		Node head = new Node(1);
		head.next = new Node(2);
		head.next.next = new Node(3);
		head.next.next.next = new Node(4);
		head.next.next.next.next = new Node(5);

		System.out.print("Original List: ");
		printList(head);

		int n = 2;
		head = deleteFromEnd(head, n);

		System.out.print("After deleting " + n + "th node from end: ");
		printList(head);
	}
}
