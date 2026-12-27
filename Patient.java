import java.util.Scanner;
import java.util.ArrayList;
class Patient{
    private int patientId;
    private String patientName;
    private int age;
    Patient(int id,String name,int a){
        patientId=id;
        patientName=name;
        age=a;
    }
    int getPatientId(){
        return patientId;
    }
    String getPatientName(){
        return patientName;
    }
    int getAge(){
        return age;
    }
    void setAge(int a){
        age=a;
    }
}
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        ArrayList<Patient>patients=new ArrayList<>();
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            int id=sc.nextInt();
            String name=sc.next();
            int age=sc.nextInt();
            Patient p=new Patient(id,name,age);
            patients.add(p);
        }
        int searchId=sc.nextInt();
        int updateId=sc.nextInt();
        int newAge=sc.nextInt();
        int removeId=sc.nextInt();
        boolean found = false;
        for(int i=0;i<patients.size();i++){
            if(patients.get(i).getPatientId()==searchId){
                System.out.println("Patient Found: " +
                    patients.get(i).getPatientId() + " " +
                    patients.get(i).getPatientName() + " " +
                    patients.get(i).getAge());

                found=true;
                break;
            }
        }
        if(!found){
            System.out.println("Patient Not Found: " + searchId);
        }
        found=false;

        for(int i=0;i<patients.size();i++){
            if(patients.get(i).getPatientId()==updateId){
                patients.get(i).setAge(newAge);
                System.out.println("Patient Age Updated Successfully");
                found=true;
                break;
            }
        }
        found=false;
        for (int i=0;i<patients.size();i++){
            if(patients.get(i).getPatientId()==removeId){
                patients.remove(i);
                System.out.println("Patient Removed Successfully");
                found=true;
                break;
            }
        }
        System.out.println("Final Patient List:");

        for (int i = 0; i < patients.size(); i++) {
            System.out.println(
                patients.get(i).getPatientId() + " " +
                patients.get(i).getPatientName() + " " +
                patients.get(i).getAge()
            );
        }
    }
}