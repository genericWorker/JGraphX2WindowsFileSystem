
import java.util.*;
public class SimpleTreeNode<T> {
    private T data = null; // name or other data about node
    private SimpleTreeNode<T> parent = null;
    private final List<SimpleTreeNode<T>> children = new ArrayList<>();
    public SimpleTreeNode(T data) {
        this.data = data;
    }
    public void addChild(SimpleTreeNode<T> child) {
        child.setParent(this);
        this.children.add(child);
    }
    public void addChild(T data) {
        SimpleTreeNode<T> newChild = new SimpleTreeNode<>(data);
        this.addChild(newChild);
    }
    @SafeVarargs
    public final SimpleTreeNode<T> addChildren(SimpleTreeNode<T>... children) {
        for (SimpleTreeNode<T> child : children) {
            child.setParent(this);
            this.children.add(child);
        }
        return this;
    }
    public List<SimpleTreeNode<T>> getChildren() {
        return children;
    }
    public T getData() {
        return data;
    }
    public void setData(T data) {
        this.data = data;
    }
    public SimpleTreeNode<T> getParent() {
        return parent;
    }
    private void setParent(SimpleTreeNode<T> parent) {
        this.parent = parent;
    }
    public String getParents(SimpleTreeNode<T> node) {
        Deque<SimpleTreeNode<T>> stack = new LinkedList<>();
        String path = "";
        SimpleTreeNode<T> parentNode = node.getParent();
        while (parentNode != null) {
            stack.push(parentNode);
            parentNode = parentNode.getParent();
        }
        for (SimpleTreeNode<T> simpleTreeNode : stack) {
            path += simpleTreeNode.data + ":";
        }
        return path;
    }
    public int childCount() {
        return getChildren().size();
    }
    // Recursive methods to print multi-level tree
    public void printChildren(SimpleTreeNode<T> node) {
// Return early if node is missing a parent
        if (node.parent == null) return;
        if (node.children.isEmpty()) {
            System.out.println(node.getParents(node) + node.data);
        } else {
            for (SimpleTreeNode<T> child : node.getChildren()) {
                System.out.println(node.getParents(child) + child.data);
                for (SimpleTreeNode<T> childOfChild : child.getChildren()) {
                    printChildren(childOfChild);
                }
            }
        }
    }
    public static void main(String[] args) {
        SimpleTreeNode<String> root = new SimpleTreeNode<>("Root");
        SimpleTreeNode<String> child1 = new SimpleTreeNode<>("Child1");
        child1.addChild("Grandchild1");
        child1.addChild("Grandchild2");
        SimpleTreeNode<String> child2 = new SimpleTreeNode<>("Child2");
        child2.addChild("Grandchild3");
        root.addChild(child1);
        root.addChild(child2);
        SimpleTreeNode<String> child3 = new SimpleTreeNode<>("Child3");
        root.addChild(child3);
        child3.addChild(new SimpleTreeNode<>("GrandChild4"));
        root.addChildren(new SimpleTreeNode<>("Child4"), new
                SimpleTreeNode<>("Child5"), new SimpleTreeNode<>("Child6"));
        for (SimpleTreeNode<String> child : root.getChildren()) {
            root.printChildren(child);
        }
    }
}
