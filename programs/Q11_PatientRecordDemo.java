import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

class PatientRecord<T1, T2> {
    private final List<T1> patientIds = new ArrayList<>();
    private final List<T2> doctorsAssigned = new ArrayList<>();

    public void addRecord(T1 patientID, T2 doctorAssigned) {
        patientIds.add(patientID);
        doctorsAssigned.add(doctorAssigned);
    }

    public void displayRecord() {
        for (int i = 0; i < patientIds.size(); i++) {
            System.out.println("Patient ID: " + patientIds.get(i) + " | Doctor Assigned: " + doctorsAssigned.get(i));
        }
    }
}

public class Q11_PatientRecordDemo {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        PatientRecord<String, String> alphanumericRecords = new PatientRecord<>();
        PatientRecord<String, String> numericStringRecords = new PatientRecord<>();

        System.out.println("--- Enter Alphanumeric Patient Record ---");
        System.out.print("Enter Alphanumeric Patient ID (e.g., PAT101): ");
        String alphaId = br.readLine().trim();
        System.out.print("Enter Doctor Name: ");
        String doc1 = br.readLine().trim();
        alphanumericRecords.addRecord(alphaId, doc1);

        System.out.println("\n--- Enter Numeric Patient ID (as String) Record ---");
        System.out.print("Enter Numeric Patient ID (e.g., 2045): ");
        String numId = br.readLine().trim();
        System.out.print("Enter Doctor Name: ");
        String doc2 = br.readLine().trim();
        numericStringRecords.addRecord(numId, doc2);

        System.out.println("\n=== Stored Hospital Patient Records ===");
        System.out.println("[Alphanumeric ID Records]");
        alphanumericRecords.displayRecord();

        System.out.println("\n[Numeric-String ID Records]");
        numericStringRecords.displayRecord();
    }
}
