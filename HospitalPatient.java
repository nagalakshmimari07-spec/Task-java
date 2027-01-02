import java.util.Scanner;
class Node{
    int id;
    String name;
    int age;
    Node prev;
    Node next;
    Node(int id,String name,int age){
        this.id=id;
        this.name=name;
        this.age=age;
        this.prev=null;
        this.next=null;
    }
}
class Hospital{
    Node head;
    Node tail;
    void addPatient(int id,String name,int age){
        Node newNode=new Node(id,name,age);
        if(head==null){
            head=tail=newNode;
        } 
        else{
            tail.next=newNode;
            newNode.prev=tail;
            tail=newNode;
        }
        System.out.println("Patient Added Successfully");
    }
    void addAtBeginning(int id,String name,int age){
        Node newNode=new Node(id,name,age);
        if(head==null){
            head=tail=newNode;
        } 
        else{
            newNode.next=head;
            head.prev=newNode;
            head=newNode;
        }
        System.out.println("Patient Added Successfully");
    }
    void displayForward(){
        Node temp=head;
        if(temp==null){
            System.out.println("No Patients Available");
            return;
        }

        while (temp != null) {
            System.out.println("ID: " + temp.id);
            System.out.println("Name: " + temp.name);
            System.out.println("Age: " + temp.age);
            temp = temp.next;
        }
    }
    void displayBackward() {

        Node temp = tail;

        if (temp == null) {
            System.out.println("No Patients Available");
            return;
        }

        while (temp != null) {
            System.out.println("ID: " + temp.id);
            System.out.println("Name: " + temp.name);
            System.out.println("Age: " + temp.age);

            temp = temp.prev;
        }
    }
    void searchPatient(int id) {

        Node temp = head;

        while (temp != null) {

            if (temp.id == id) {
                System.out.println("Patient Found");
                System.out.println("Name: " + temp.name);
                System.out.println("Age: " + temp.age);
                return;
            }

            temp = temp.next;
        }

        System.out.println("Patient Not Found");
    }
}

public class HospitalPatient{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Hospital h = new Hospital();

        while (true) {

            System.out.println("\n--- HOSPITAL MANAGEMENT ---");
            System.out.println("1. Add Patient");
            System.out.println("2. Add at Beginning");
            System.out.println("3. Display Forward");
            System.out.println("4. Display Backward");
            System.out.println("5. Search Patient");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    h.addPatient(id, name, age);
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    age = sc.nextInt();

                    h.addAtBeginning(id, name, age);
                    break;

                case 3:
                    h.displayForward();
                    break;

                case 4:
                    h.displayBackward();
                    break;

                case 5:
                    System.out.print("Enter Patient ID: ");
                    int searchId = sc.nextInt();

                    h.searchPatient(searchId);
                    break;

                case 6:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
