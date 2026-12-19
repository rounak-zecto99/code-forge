class Node {
    int val;
    Node next;

    Node(int val) {
        this.val = val;
    }
}

class MyLinkedList {
    Node head;
    Node tail;
    int size;
    public MyLinkedList() {
        head = new Node(-1);
        tail = new Node(-1); // both and head and tail point to same
        head.next = tail;
        size = 0;
    }

    public int get(int index) {
        Node temp = head.next;
        for (int i = 0; i < index; i++) {

            temp = temp.next;

            if (temp == null) {
                return -1;
            }
        }
        return temp.val;

    }

    public void addAtHead(int val) {
        Node temp = head.next;
        Node v = new Node(val);
        head.next = v;
        v.next = temp;
        size++;
    }

    public void addAtTail(int val) {
        // Node temp = head;

        // while(temp.next.val != null){
        //     if(temp.next.val == -1){
        //         break;
        //     }
        //     temp = temp.next;
        // }
        // Node k = temp.next
        tail.val = val;
        Node k = new Node(-1);
        tail.next = k;
        tail = tail.next;
        size++;
    }

    public void addAtIndex(int index, int val) {

        if(index > size)
        return;

        Node temp = head;

        while(index-- > 0){
            temp = temp.next;
        }
        Node k = temp.next;
        Node kj = new Node (val);
        temp.next = kj;
        kj.next = k;

        size++;
    }

    public void deleteAtIndex(int index) {
        Node temp = head;
        if(index >= size)
        return;

        while(index-- > 0){

            temp = temp.next;
        }
        temp.next = temp.next.next;
        size--;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */