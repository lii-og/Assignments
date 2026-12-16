package assignment_1;

public class LinkedListOddQuestions {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println(" -> null");
    }

    // Question 7: Search for an element in a singly linked list and return its position (1-based).
    // Returns -1 if the element is not found.
    public int searchPosition(int target) {
        Node current = head;
        int position = 1;

        while (current != null) {
            if (current.data == target) {
                return position;
            }
            current = current.next;
            position++;
        }

        return -1;
    }

    // Question 9: Remove a node at a specific position (1-based) from a singly linked list.
    // Returns true if removed successfully, or false if the position is invalid or list is empty.
    public boolean removeAtPosition(int position) {
        if (head == null || position < 1) {
            return false;
        }

        if (position == 1) {
            head = head.next;
            return true;
        }

        Node current = head;
        int index = 1;

        while (current != null && index < position - 1) {
            current = current.next;
            index++;
        }

        if (current == null || current.next == null) {
            return false;
        }

        current.next = current.next.next;
        return true;
    }

    public static void main(String[] args) {
        LinkedListOddQuestions list = new LinkedListOddQuestions();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);
        list.addLast(50);

        System.out.print("Initial list: ");
        list.printList();

        // Question 7 test
        int pos30 = list.searchPosition(30);
        int pos99 = list.searchPosition(99);
        System.out.println("Question 7 - Position of 30: " + pos30);
        System.out.println("Question 7 - Position of 99: " + pos99);

        // Question 9 test
        boolean removed = list.removeAtPosition(3);
        System.out.println("Question 9 - Removed position 3? " + removed);
        System.out.print("List after removeAtPosition(3): ");
        list.printList();
    }
}