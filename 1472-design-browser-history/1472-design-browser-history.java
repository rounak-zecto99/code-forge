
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
    Node last;

    int steps;
    int max;

    public BrowserHistory(String homepage) {
        head = new Node(homepage);
        cur = head;
        last = head;

        steps = 0;
        max = 0;
    }

    public void visit(String url) {
        Node temp = new Node(url);

        cur.next = temp;
        temp.prev = cur;

        cur = temp;

        steps++;
        max = steps;
        last = temp;
    }

    public String back(int x) {
        if (x >= steps) {
            cur = head;
            steps = 0;
            return cur.val;
        }

        steps -= x;

        while (x-- > 0) {
            cur = cur.prev;
        }

        return cur.val;
    }

    public String forward(int x) {
        if (steps + x >= max) {
            cur = last;
            steps = max;
            return cur.val;
        }

        steps += x;

        while (x-- > 0) {
            cur = cur.next;
        }

        return cur.val;
    }
}
