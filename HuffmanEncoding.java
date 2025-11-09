import java.util.*;

// A node in the Huffman Tree
class HuffmanNode {
    char ch;
    int freq;
    HuffmanNode left, right;
}

// Comparator for the priority queue (based on frequency)
class MyComparator implements Comparator<HuffmanNode> {
    public int compare(HuffmanNode x, HuffmanNode y) {
        return x.freq - y.freq;
    }
}

public class HuffmanEncoding {

    // Recursive function to print Huffman codes
    public static void printCodes(HuffmanNode root, String code) {
        if (root == null)
            return;

        // If it's a leaf node, print the character and its code
        if (root.left == null && root.right == null) {
            System.out.println(root.ch + ": " + code);
            return;
        }

        // Traverse left (0) and right (1)
        printCodes(root.left, code + "0");
        printCodes(root.right, code + "1");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the text to encode: ");
        String text = sc.nextLine();

        // Step 1: Count frequency of each character
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : text.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        // Step 2: Create a min heap (priority queue)
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>(new MyComparator());

        // Step 3: Create a leaf node for each character and add to queue
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            HuffmanNode node = new HuffmanNode();
            node.ch = entry.getKey();
            node.freq = entry.getValue();
            node.left = null;
            node.right = null;
            pq.add(node);
        }

        // Step 4: Build the Huffman tree
        while (pq.size() > 1) {
            HuffmanNode left = pq.poll();   // smallest freq
            HuffmanNode right = pq.poll();  // second smallest freq

            HuffmanNode newNode = new HuffmanNode();
            newNode.ch = '-'; // internal node
            newNode.freq = left.freq + right.freq;
            newNode.left = left;
            newNode.right = right;

            pq.add(newNode);
        }

        // Step 5: Print Huffman Codes
        HuffmanNode root = pq.peek();
        System.out.println("\nHuffman Codes:");
        printCodes(root, "");

        sc.close();
    }
}
