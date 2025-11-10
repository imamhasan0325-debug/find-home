package roomfinder;


public class Room {
    private String area, exactAddress, ownerName, phoneNumber;
    private double rent;
    private int roomCount;

    public Room(String area, String exactAddress, String ownerName, String phoneNumber, double rent, int roomCount){
        this.area = area;
        this.exactAddress = exactAddress;
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.rent = rent;
        this.roomCount = roomCount;
    }

    public String getArea(){ return area; }
    public String getExactAddress(){ return exactAddress; }
    public String getOwnerName(){ return ownerName; }
    public String getPhoneNumber(){ return phoneNumber; }
    public double getRent(){ return rent; }
    public int getRoomCount(){ return roomCount; }
}






