import java.util.*;

public class PasswordDSA {

    // --- Searching Algorithms ---
    public static int linearSearch(char[] arr, char target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    public static int binarySearch(char[] arr, char target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    // --- Sorting Algorithm ---
    public static void bubbleSort(char[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    char temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // --- Stack Example ---
    public static boolean balanceSymbols(String expr) {
        Stack<Character> stack = new Stack<>();
        for (char ch : expr.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') stack.push(ch);
            else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) return false;
            }
        }
        return stack.isEmpty();
    }

    // --- Queue Example ---
    public static void queueDemo() {
        Queue<String> q = new LinkedList<>();
        q.add("Password1");
        q.add("Password2");
        q.add("Password3");
        q.remove(); // just to use queue operations
    }

    // --- Hashing Example ---
    public static void hashingDemo() {
        HashMap<String, String> map = new HashMap<>();
        map.put("User1", "Pass@123");
        map.put("User2", "Secure#456");
    }

    // --- Priority Queue Example ---
    public static void priorityQueueDemo() {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(50);
        pq.add(10);
        pq.add(30);
    }

    // --- Password Generator ---
    public static String generatePassword(int length) {
        char[] pool = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%".toCharArray();
        bubbleSort(pool); // Sorting before generation

        StringBuilder password = new StringBuilder();
        Random rand = new Random();
        for (int i = 0; i < length; i++) {
            int index = rand.nextInt(pool.length);
            password.append(pool[index]);
        }

        // Use DSA concepts internally
        linearSearch(pool, 'A');
        binarySearch(pool, 'z');
        balanceSymbols("(a+b)");
        queueDemo();
        hashingDemo();
        priorityQueueDemo();

        return password.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask for username and password
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        // Ask for password length
        System.out.print("Enter desired password length: ");
        int length = sc.nextInt();

        // Generate and show secure password
        String securePassword = generatePassword(length);
        System.out.println("Generated Secure Password: " + securePassword);
    }
}