package models;

public class LabEquipment extends InventoryItem {

    private String labName;
    private String calibrationDate;

    public LabEquipment(int id, String name, String labName, String calibrationDate) {
        super(id, name);
        this.labName = labName;
        this.calibrationDate = calibrationDate;
    }

    public String getLabName() {
        return labName;
    }

    public String getCalibrationDate() {
        return calibrationDate;
    }

    @Override
    public String toString() {
        return "LabEquipment [ID=" + id +
                ", Name=" + name +
                ", Lab=" + labName +
                ", Calibration Date=" + calibrationDate +
                ", Available=" + available + "]";
    }
}
