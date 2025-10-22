package model;

// A data class (POJO) that holds all information for a single travel journey.
public class Travel {
    private String id;
    private String vehicleType;
    private String type; // e.g., "2+1" for bus, "3+3" for plane
    private String origin;
    private String destination;
    private String date;
    private double price;
    private String clock;

    public Travel(String id, String vehicleType, String origin, String destination, String date, double price,String type, String clock) {
        this.id = id;
        this.vehicleType = vehicleType;
        this.type = type;
        this.origin = origin;
        this.destination = destination;
        this.date = date;
        this.price = price;
        this.clock = clock;
    }

    // Standard getters and setters for travel properties.
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getClock() {
        return clock;
    }

    public void setClock(String clock) {
        this.clock = clock;
    }
}