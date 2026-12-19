import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List list = new List();
        int N = sc.nextInt();
        while (N-- > 0) {
            String command = sc.next();
            if (command.equals("push_front")) list.push_front(sc.nextInt());
            else if (command.equals("push_back")) list.push_back(sc.nextInt());
            else if (command.equals("pop_front")) System.out.println(list.pop_front());
            else if (command.equals("pop_back")) System.out.println(list.pop_back());
            else if (command.equals("size")) System.out.println(list.size());
            else if (command.equals("empty")) System.out.println(list.empty());
            else if (command.equals("front")) System.out.println(list.front());
            else System.out.println(list.back());
        }
    }
    private static class List {
        Node head;
        Node tail;
        int size;

        List() {
            this.size = 0;
            this.head = this.tail = null;
        }

        private void push_front(int n) {
            Node newNode = new Node(n, null, head);
            size++;
            if (head != null) head.prev = newNode;
            else tail = newNode;
            head = newNode;
        }

        private void push_back(int n) {
            Node newNode = new Node(n, tail, null);
            size++;
            if (tail != null) tail.next = newNode;
            else head = newNode;
            tail = newNode;
        }

        private int pop_front() {
            Node del = head;
            head = head.next;
            if (head != null) head.prev = null;
            else tail = null;
            size--;
            return del.data;
        }

        private int pop_back() {
            Node del = tail;
            tail = tail.prev;
            if (tail != null) tail.next = null;
            else head = null;
            size--;
            return del.data;
        }

        private int size() {
            return size;
        }

        private int empty() {
            return size == 0 ? 1 : 0;
        }

        private int front() {
            return head.data;
        }

        private int back() {
            return tail.data;
        }
    }
    private static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data, Node prev, Node next) {
            this.data = data;
            this.prev = prev;
            this.next = next;
        }
    }
}