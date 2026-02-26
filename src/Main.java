class BTreeNode {

    // - Số key tối đa = 2*t - 1
    // - Số child tối đa = 2*t
    int t = 2;

    // Mảng lưu các key trong node
    // Với t = 2 => tối đa 3 key
    int[] keys = new int[2 * t - 1];

    // Mảng lưu các node con
    // Với t = 2 => tối đa 4 node con
    BTreeNode[] children = new BTreeNode[2 * t];

    // Số lượng key hiện tại trong node
    int n = 0;

    // Đánh dấu node có phải là lá không
    // true = node lá (không có con)
    // false = node trung gian
    boolean leaf = true;

    void insert(int key) {

        // Bắt đầu từ vị trí key cuối cùng
        int i = n - 1;

        if (leaf) {
            // Dịch các key lớn hơn sang phải
            // để tạo chỗ trống cho key mới
            while (i >= 0 && keys[i] > key) {
                keys[i + 1] = keys[i];
                i--;
            }
            // Chèn key mới vào đúng vị trí
            keys[i + 1] = key;
            n++;
        }
    }

    void printNode() {
        for (int i = 0; i < n; i++) {
            System.out.print(keys[i] + " ");
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        BTreeNode node = new BTreeNode();
        node.insert(10);
        node.insert(20);
        node.insert(15);
        System.out.println("Keys trong node sau khi insert:");
        node.printNode();
    }
}