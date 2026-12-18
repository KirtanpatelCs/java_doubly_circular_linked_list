A browser starts on a homepage. Visiting a new URL adds it after the current page and clears all forward history.
Moving back by S steps or forward by S steps changes the current page, but you cannot go back past the first page
or forward past the last page. Write a Java program that stores the history in a doubly linked list (each node holds
a String URL, with prev and next references) and processes the given operations.
Input Format: The first line contains the homepage URL. The second line contains an integer Q, the number of
operations. Each of the next Q lines contains one operation: visit URL, back S or forward S.
Output Format: For every back and forward operation, print the URL of the current page after the move, each on a
new line.
LeetCode:
  class Node {
    String url;
    Node prev; Node next;
}
class BrowserHistory {
    private static class Node {
        String url;
        Node prev;
        Node next;

        Node(String url) {
            this.url = url;
        }
    }

    private Node current;

    public BrowserHistory(String homepage) {
        current = new Node(homepage);
    }

    public void visit(String url) {
        Node nextPage = new Node(url);
        nextPage.prev = current;
        current = nextPage;
    }

    public String back(int steps) {
        while (steps > 0 && current.prev != null) {
            current = current.prev;
            steps--;
        }
        return current.url;
    }

    public String forward(int steps) {
        while (steps > 0 && current.next != null) {
            current = current.next;
            steps--;
        }
        return current.url;
    }
}
