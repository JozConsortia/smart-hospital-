package shtms.model;

public class Medication {
    private int medId;
    private String medName;
    private int stockLevel;
    private String unit;
    private int reorderLevel;

    public Medication() {}

    // Getters and setters
    public int getMedId() { return medId; }
    public void setMedId(int medId) { this.medId = medId; }
    public String getMedName() { return medName; }
    public void setMedName(String medName) { this.medName = medName; }
    public int getStockLevel() { return stockLevel; }
    public void setStockLevel(int stockLevel) { this.stockLevel = stockLevel; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public int getReorderLevel() { return reorderLevel; }
    public void setReorderLevel(int reorderLevel) { this.reorderLevel = reorderLevel; }
}