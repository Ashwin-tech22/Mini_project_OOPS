package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AttendanceController {

    @FXML private TextField employeeIdField;
    @FXML private TableView<AttendanceRecord> attendanceTable;
    @FXML private TableColumn<AttendanceRecord, String> colEmpId;
    @FXML private TableColumn<AttendanceRecord, String> colLogin;
    @FXML private TableColumn<AttendanceRecord, String> colLogout;

    private ObservableList<AttendanceRecord> data = FXCollections.observableArrayList();
    private static final String FILE_NAME = "attendance_data.csv";

    @FXML
    public void initialize() {
        colEmpId.setCellValueFactory(cell -> cell.getValue().employeeIdProperty());
        colLogin.setCellValueFactory(cell -> cell.getValue().loginTimeProperty());
        colLogout.setCellValueFactory(cell -> cell.getValue().logoutTimeProperty());
        attendanceTable.setItems(data);
        loadAttendanceData();
    }

    @FXML
    private void handleLogin() {
        String employeeId = employeeIdField.getText();
        if (employeeId.isEmpty()) return;

        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        AttendanceRecord record = new AttendanceRecord(employeeId, time, "");
        data.add(record);
        saveAttendanceData();
        employeeIdField.clear();
    }

    @FXML
    private void handleLogout() {
        String employeeId = employeeIdField.getText();
        if (employeeId.isEmpty()) return;

        for (AttendanceRecord record : data) {
            if (record.getEmployeeId().equals(employeeId) && record.getLogoutTime().isEmpty()) {
                record.setLogoutTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                break;
            }
        }
        attendanceTable.refresh();
        saveAttendanceData();
        employeeIdField.clear();
    }

    private void loadAttendanceData() {
        data.clear();
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3)
                    data.add(new AttendanceRecord(parts[0], parts[1], parts[2]));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void saveAttendanceData() {
        try (FileWriter writer = new FileWriter(FILE_NAME, false)) {
            for (AttendanceRecord record : data) {
                writer.append(record.getEmployeeId()).append(",");
                writer.append(record.getLoginTime()).append(",");
                writer.append(record.getLogoutTime()).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
