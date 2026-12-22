package composite_pattern;

import java.util.ArrayList;
import java.util.List;

interface Node {
    int size();
}

class File implements Node {
    private final int size;

    public File(int size) {
        this.size = size;
    }

    public int size() {
        return this.size;
    }
}

class Folder implements Node {
    private final List<Node> children = new ArrayList<>();

    void add(Node node) {
        children.add(node);
    }

    public int size() {
        int total = 0;
        for (Node child : children)
            total += child.size();
        return total;
    }
}

public class CompositePattern {
    public static void main(String[] args) {
        Folder root = new Folder();
        Folder photos = new Folder();
        photos.add(new File(200));
        photos.add(new File(300));
        root.add(photos);
        root.add(new File(100));
        System.out.println(root.size());
    }
}
