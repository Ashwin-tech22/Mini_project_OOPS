package application;

import java.io.*;
import java.util.*;

public class AttendanceManager {
    private static final String FILE_PATH = "attendance_data.csv";

    // append one record (used when you want to append)
    public static void appendRecord(AttendanceRecord record) {
        try (FileWriter fw = new FileWriter(FILE_PATH, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(record.getEmployeeId() + "," +
                     record.getLoginTime() + "," +
                     record.getLogoutTime());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // load all records into List<AttendanceRecord> (strings)
    public static List<AttendanceRecord> loadRecords() {
        List<AttendanceRecord> records = new ArrayList<>();
        File f = new File(FILE_PATH);
        if (!f.exists()) return records;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1); // keep empty fields
                String emp = data.length > 0 ? data[0] : "";
                String login = data.length > 1 ? data[1] : "";
                String logout = data.length > 2 ? data[2] : "";
                records.add(new AttendanceRecord(emp, login, logout));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return records;
    }

    // overwrite entire CSV from a list (useful when you update many rows)
    public static void saveAllRecords(List<AttendanceRecord> records) {
        try (FileWriter fw = new FileWriter(FILE_PATH, false);
             BufferedWriter bw = new BufferedWriter(fw)) {
            for (AttendanceRecord r : records) {
                bw.write(r.getEmployeeId() + "," + r.getLoginTime() + "," + r.getLogoutTime());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
