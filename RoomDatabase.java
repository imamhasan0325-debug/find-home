package roomfinder;
import java.util.*;
import java.io.*;

public class RoomDatabase {
    private List<Room> rooms = new ArrayList<>();
    private static final String FILE_PATH = "rooms.txt";

    public RoomDatabase(){
        loadRooms();
        if(rooms.isEmpty()){ // Add demo rooms
            // Demo Room Data (50 entries)
rooms.add(new Room("Dhanmondi","House #12, Road 27","Mr. Rahman","01711-123456",12000,2));
rooms.add(new Room("Mirpur","Sector 10, Near Lake","Ms. Sultana","01722-654321",9000,1));
rooms.add(new Room("Mirpur","Sector 22, Near Lake","Mr. Maja","01722-654321",9000,1));
rooms.add(new Room("Uttara","House #45, Road 7, Sector 5","Mr. Hasan","01811-789012",15000,2));
rooms.add(new Room("Banani","House #10, Road 11","Ms. Karim","01733-987654",20000,3));
rooms.add(new Room("Mohammadpur","House #33, Asad Avenue","Mr. Hossain","01912-345678",10000,2));
rooms.add(new Room("Gulshan","House #22, Road 35","Mrs. Chowdhury","01755-222333",25000,3));
rooms.add(new Room("Bashundhara","Block C, Road 9","Mr. Alam","01618-777888",18000,2));
rooms.add(new Room("Rampura","House #14, West Rampura","Mr. Kabir","01744-112233",8500,1));
rooms.add(new Room("Khilgaon","Tilpapara, Block B","Ms. Jahan","01822-998877",9500,1));
rooms.add(new Room("Shantinagar","Flat #B3, Shanti Tower","Mr. Zaman","01777-665544",14000,2));
rooms.add(new Room("Malibagh","House #6, Chowdhury Para","Mr. Nayeem","01933-443322",11000,1));
rooms.add(new Room("Motijheel","Commercial Area, Building #5","Mr. Karim","01766-112200",13000,1));
rooms.add(new Room("Tejgaon","Indira Road, House #8","Mr. Azad","01555-443388",12000,2));
rooms.add(new Room("Banasree","Block D, Road 5","Ms. Liza","01799-667788",10000,1));
rooms.add(new Room("Notun Bazar","House #7, Road 3","Mr. Imtiaz","01788-334455",12500,2)); // 👈 your custom one
rooms.add(new Room("Uttara","House #90, Road 11, Sector 7","Mr. Tanvir","01999-556677",16000,2));
rooms.add(new Room("Dhanmondi","Road 8A, House #15","Mr. Tuhin","01888-221133",13500,1));
rooms.add(new Room("Mirpur","Block C, Pallabi","Mr. Rahat","01766-554433",9500,1));
rooms.add(new Room("Mohakhali","Wireless Gate, House #9","Mrs. Faria","01911-667788",17500,2));
rooms.add(new Room("Gulshan","House #2, Road 99","Mr. Zubair","01744-998877",26000,3));
rooms.add(new Room("Banani","House #5, Road 17","Mr. Faisal","01855-112233",19500,2));
rooms.add(new Room("Shyamoli","House #11, Block B","Mr. Rakib","01900-778899",8500,1));
rooms.add(new Room("Khilkhet","Nikunja 2, Road 4","Ms. Samiha","01733-889900",12000,2));
rooms.add(new Room("Malibagh","Taltola, House #2","Mr. Arafat","01822-556677",10000,1));
rooms.add(new Room("Rampura","East Rampura, House #17","Mr. Nahid","01711-443355",9200,1));
rooms.add(new Room("Uttara","Sector 9, House #21","Mr. Sohel","01555-889977",14500,2));
rooms.add(new Room("Bashundhara","Block D, Road 11","Ms. Nabila","01766-223344",17000,2));
rooms.add(new Room("Gulshan","House #15, Road 50","Mr. Omar","01811-667700",27000,3));
rooms.add(new Room("Banasree","Block E, Road 6","Mr. Farid","01744-113322",10500,1));
rooms.add(new Room("Tejgaon","West Nakhalpara, House #4","Mr. Kamal","01677-991122",11500,1));
rooms.add(new Room("Dhanmondi","House #40, Road 15A","Mr. Rubel","01712-556699",15500,2));
rooms.add(new Room("Mirpur","Section 6, Block A","Mr. Parvez","01855-443355",8700,1));
rooms.add(new Room("Mohammadpur","Iqbal Road, House #17","Mr. Javed","01733-667799",13000,2));
rooms.add(new Room("Banani","House #3, Road 4","Mrs. Rupa","01922-778866",18500,2));
rooms.add(new Room("Shantinagar","Flat #A2, Sunrise Tower","Mr. Karim","01755-667788",14200,2));
rooms.add(new Room("Khilgaon","Block D, Chowdhury Para","Mr. Siam","01522-556644",9800,1));
rooms.add(new Room("Malibagh","Railgate, House #9","Mr. Tareq","01733-889977",10700,1));
rooms.add(new Room("Rampura","Green Road, House #3","Mr. Shahin","01999-223311",9500,1));
rooms.add(new Room("Uttara","Sector 11, House #45","Mr. Adnan","01711-667799",16500,2));
rooms.add(new Room("Bashundhara","Block E, Road 12","Mr. Rafi","01888-332244",19000,2));
rooms.add(new Room("Dhanmondi","House #5, Road 32","Mr. Riaz","01799-443322",21000,3));
rooms.add(new Room("Gulshan","House #23, Road 60","Mr. Hadi","01955-778899",27500,3));
rooms.add(new Room("Banani","House #18, Road 19","Mr. Anik","01777-667788",19800,2));
rooms.add(new Room("Tejgaon","Farmgate, House #6","Mr. Sayeed","01699-223344",12500,1));
rooms.add(new Room("Mohakhali","DOHS, House #13","Mr. Shafayet","01833-443311",18500,2));
rooms.add(new Room("Khilgaon","Block A, House #10","Mr. Irfan","01744-665533",10200,1));
rooms.add(new Room("Banasree","Block B, Road 2","Mr. Maruf","01899-667799",11200,1));
rooms.add(new Room("Shyamoli","Ring Road, House #8","Mr. Amin","01722-334411",9200,1));
rooms.add(new Room("Notun Bazar","House #19, Road 5","Mr. Imtiaz","01788-556677",12800,2)); // 👈 second Imtiaz entry
rooms.add(new Room("Mohammadpur","Lalmatia, House #9","Mr. Shuvo","01811-223344",12500,2));

            saveRooms();
        }
    }

    public void addRoom(Room room){
        rooms.add(room);
        saveRooms();
    }

    public List<Room> searchByArea(String area){
        List<Room> result = new ArrayList<>();
        for(Room r : rooms){
            if(r.getArea().equalsIgnoreCase(area)){
                result.add(r);
            }
        }
        return result;
    }

    public Set<String> getAllAreas(){
        Set<String> areas = new TreeSet<>();
        for(Room r : rooms) areas.add(r.getArea());
        return areas;
    }

    private void saveRooms(){
        try(PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH))){
            for(Room r: rooms){
                pw.println(r.getArea() + "," + r.getExactAddress() + "," + r.getOwnerName() + "," +
                        r.getPhoneNumber() + "," + r.getRent() + "," + r.getRoomCount());
            }
        }catch(IOException e){ System.err.println("Error saving rooms: "+e.getMessage()); }
    }

    private void loadRooms(){
        File file = new File(FILE_PATH);
        if(!file.exists()) return;
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            while((line = br.readLine()) != null){
                String[] data = line.split(",");
                if(data.length == 6){
                    rooms.add(new Room(data[0], data[1], data[2], data[3],
                            Double.parseDouble(data[4]), Integer.parseInt(data[5])));
                }
            }
        }catch(IOException e){ System.err.println("Error loading rooms: "+e.getMessage()); }
    }
}






