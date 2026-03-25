import java.util.*;

// ===== Patient =====
class Patient {
    int id;
    String name;
    int severity;

    Patient(int id, String name, int severity) {
        this.id = id;
        this.name = name;
        this.severity = severity;
    }

    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Severity: " + severity;
    }
}

// ===== Singly Linked List =====
class SLL {
    class Node {
        Patient data;
        Node next;

        Node(Patient d) {
            data = d;
        }
    }

    Node head;

    void add(Patient p) {
        Node n = new Node(p);
        if (head == null) {
            head = n;
        } else {
            Node t = head;
            while (t.next != null) t = t.next;
            t.next = n;
        }
    }

    void display(Node node) {
        if (node == null) return;
        System.out.println(node.data);
        display(node.next);
    }

    Node search(Node node, int id) {
        if (node == null) return null;
        if (node.data.id == id) return node;
        return search(node.next, id);
    }
}

// ===== Doubly Linked List =====
class DLL {
    class Node {
        Patient data;
        Node prev, next;

        Node(Patient d) {
            data = d;
        }
    }

    Node head;

    void add(Patient p) {
        Node n = new Node(p);
        if (head == null) {
            head = n;
        } else {
            Node t = head;
            while (t.next != null) t = t.next;
            t.next = n;
            n.prev = t;
        }
    }
}

// ===== Circular Linked List =====
class CLL {
    class Node {
        String doctor;
        Node next;

        Node(String d) {
            doctor = d;
        }
    }

    Node head;

    void add(String doc) {
        Node n = new Node(doc);
        if (head == null) {
            head = n;
            n.next = head;
        } else {
            Node t = head;
            while (t.next != head) t = t.next;
            t.next = n;
            n.next = head;
        }
    }

    void display(int rounds) {
        if (head == null) return;
        Node t = head;
        for (int i = 0; i < rounds; i++) {
            System.out.println("Doctor: " + t.doctor);
            t = t.next;
        }
    }
}

// ===== Main System =====
public class HospitalSystem {

    static Scanner sc = new Scanner(System.in);

    // Priority queue (higher severity first)
    static PriorityQueue<Patient> queue =
        new PriorityQueue<>((a, b) -> b.severity - a.severity);

    // Track IDs already in queue
    static Set<Integer> inQueue = new HashSet<>();

    static Stack<Patient> history = new Stack<>();
    static SLL patientList = new SLL();
    static DLL treatmentHistory = new DLL();
    static CLL doctors = new CLL();

    // Current doctor pointer for rotation
    static CLL.Node currentDoctor;

    static int idCounter = 1;

    public static void main(String[] args) {

        // Initialize doctors
        doctors.add("Dr.A");
        doctors.add("Dr.B");
        doctors.add("Dr.C");

        currentDoctor = doctors.head;

        while (true) {
            System.out.println("\n=== HOSPITAL SYSTEM ===");
            System.out.println("1. Add Patient");
            System.out.println("2. Enqueue Patient");
            System.out.println("3. Call Next Patient");
            System.out.println("4. Show All Patients");
            System.out.println("5. Search Patient");
            System.out.println("6. Show History");
            System.out.println("7. Show Doctors");
            System.out.println("8. Show Queue");
            System.out.println("0. Exit");

            int choice = safeInt();

            switch (choice) {
                case 1: addPatient(); break;
                case 2: enqueuePatient(); break;
                case 3: callPatient(); break;
                case 4: patientList.display(patientList.head); break;
                case 5: searchPatient(); break;
                case 6: showHistory(); break;
                case 7: doctors.display(6); break;
                case 8: showQueue(); break;
                case 0: return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // Safe integer input
    static int safeInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Enter number only: ");
            }
        }
    }

    // Add patient with validation
    static void addPatient() {
        System.out.print("Name: ");
        String name = sc.nextLine();

        int sev;
        while (true) {
            System.out.print("Severity (1-5): ");
            sev = safeInt();
            if (sev >= 1 && sev <= 5) break;
            System.out.println("Invalid severity. Must be 1-5.");
        }

        Patient p = new Patient(idCounter++, name, sev);
        patientList.add(p);

        System.out.println("Patient added");
    }

    // Enqueue patient with retry option
    static void enqueuePatient() {
        while (true) {
            System.out.print("Enter ID: ");
            int id = safeInt();

            SLL.Node found = patientList.search(patientList.head, id);

            if (found == null) {
                System.out.println("Patient not found");
                System.out.println("1. Try again");
                System.out.println("2. Back");

                int choice = safeInt();
                if (choice == 2) return;

            } else {
                if (inQueue.contains(id)) {
                    System.out.println("Already in queue");
                    return;
                }

                queue.add(found.data);
                inQueue.add(id);

                System.out.println("Added to queue");
                return;
            }
        }
    }

    // Call next patient and rotate doctor
    static void callPatient() {
        if (queue.isEmpty()) {
            System.out.println("No patients");
            return;
        }

        Patient p = queue.poll();
        inQueue.remove(p.id);

        System.out.println("Calling: " + p);
        System.out.println("Doctor: " + currentDoctor.doctor);

        // Rotate doctor
        currentDoctor = currentDoctor.next;

        history.push(p);
        treatmentHistory.add(p);
    }

    // Search patient
    static void searchPatient() {
        System.out.print("Enter ID: ");
        int id = safeInt();

        SLL.Node found = patientList.search(patientList.head, id);

        if (found != null) {
            System.out.println(found.data);
        } else {
            System.out.println("Not found");
        }
    }

    // Show history
    static void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No history");
            return;
        }

        for (Patient p : history) {
            System.out.println(p);
        }
    }

    // Show queue in priority order
    static void showQueue() {
        if (queue.isEmpty()) {
            System.out.println("Queue empty");
            return;
        }

        PriorityQueue<Patient> temp = new PriorityQueue<>(queue);

        while (!temp.isEmpty()) {
            System.out.println(temp.poll());
        }
    }
}