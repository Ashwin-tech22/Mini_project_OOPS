package application;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class AttendanceRecord {
    private final StringProperty employeeId;
    private final StringProperty loginTime;
    private final StringProperty logoutTime;

    public AttendanceRecord(String employeeId, String loginTime, String logoutTime) {
        this.employeeId = new SimpleStringProperty(employeeId);
        this.loginTime = new SimpleStringProperty(loginTime);
        this.logoutTime = new SimpleStringProperty(logoutTime);
    }

    public String getEmployeeId() { return employeeId.get(); }
    public String getLoginTime() { return loginTime.get(); }
    public String getLogoutTime() { return logoutTime.get(); }

    public void setEmployeeId(String id) { this.employeeId.set(id); }
    public void setLoginTime(String time) { this.loginTime.set(time); }
    public void setLogoutTime(String time) { this.logoutTime.set(time); }

    public StringProperty employeeIdProperty() { return employeeId; }
    public StringProperty loginTimeProperty() { return loginTime; }
    public StringProperty logoutTimeProperty() { return logoutTime; }
}
