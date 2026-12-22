
class Node {
    String val;
    Node prev;
    Node next;

    public Node(String a) {
        this.val = a;
    }
}

class BrowserHistory {
    Node cur;
    Node head;

    public BrowserHistory(String homepage) {
        head = new Node(homepage);
        cur = head;
    }

    public void visit(String url) {
        Node temp = new Node(url);

        cur.next = temp;
        temp.prev = cur;

        cur = temp;
    }

    public String back(int x) {
        while (x > 0 && cur.prev != null) {
            cur = cur.prev;
            x--;
        }

        return cur.val;
    }

    public String forward(int x) {
        while (x > 0 && cur.next != null) {
            cur = cur.next;
            x--;
        }

        return cur.val;
    }
}
