import composite.Floor;
import composite.Room;
import composite.SmartHome;
import leaf.AirConditioner;
import leaf.Fan;
import leaf.Light;
import leaf.SecurityCamera;

public class Main {

    public static void main(String[] args) {

        // ── Build leaves ──────────────────────────────────────────────
        Light  ceilingLight  = new Light ("Ceiling Light",    15);
        Light  floorLamp     = new Light ("Floor Lamp",       10);
        Fan    ceilingFan    = new Fan   ("Ceiling Fan",      75);
        AirConditioner acLiving = new AirConditioner("Living Room AC", 1800);

        Light  kitchenLight  = new Light ("Kitchen Light",    20);
        Fan    exhaustFan    = new Fan   ("Exhaust Fan",      40);

        Light  bedsideLamp   = new Light ("Bedside Lamp",      8);
        Fan    pedestalFan   = new Fan   ("Pedestal Fan",     55);
        AirConditioner acBed = new AirConditioner("Bedroom AC", 1500);

        SecurityCamera frontCam = new SecurityCamera("Front Door Camera", 12);
        SecurityCamera backCam  = new SecurityCamera("Back Yard Camera",  12);

        // ── Build composite rooms ─────────────────────────────────────
        Room livingRoom = new Room("Living Room");
        livingRoom.addDevice(ceilingLight);
        livingRoom.addDevice(floorLamp);
        livingRoom.addDevice(ceilingFan);
        livingRoom.addDevice(acLiving);

        Room kitchen = new Room("Kitchen");
        kitchen.addDevice(kitchenLight);
        kitchen.addDevice(exhaustFan);

        Room masterBedroom = new Room("Master Bedroom");
        masterBedroom.addDevice(bedsideLamp);
        masterBedroom.addDevice(pedestalFan);
        masterBedroom.addDevice(acBed);

        Room securityZone = new Room("Security Zone");
        securityZone.addDevice(frontCam);
        securityZone.addDevice(backCam);

        // ── Build composite floors ────────────────────────────────────
        Floor groundFloor = new Floor("Ground Floor");
        groundFloor.addRoom(livingRoom);
        groundFloor.addRoom(kitchen);

        Floor firstFloor = new Floor("First Floor");
        firstFloor.addRoom(masterBedroom);
        firstFloor.addRoom(securityZone);

        // ── Build root composite ──────────────────────────────────────
        SmartHome home = new SmartHome("Al-Rashid Residence");
        home.addFloor(groundFloor);
        home.addFloor(firstFloor);

        // ── Demo 1 : turn ON entire home with one call ────────────────
        System.out.println("\n=== Demo 1: Turn ON entire home ===");
        home.turnOn();
        printStatus(home);

        // ── Demo 2 : turn OFF ground floor only ───────────────────────
        System.out.println("\n=== Demo 2: Turn OFF Ground Floor ===");
        groundFloor.turnOff();
        printStatus(home);

        // ── Demo 3 : turn OFF one room only ───────────────────────────
        System.out.println("\n=== Demo 3: Turn OFF Master Bedroom ===");
        masterBedroom.turnOff();
        printStatus(home);

        // ── Demo 4 : full shutdown ────────────────────────────────────
        System.out.println("\n=== Demo 4: Full shutdown ===");
        home.turnOff();
        printStatus(home);
    }

    private static void printStatus(SmartHome home) {
        System.out.println();
        home.displayStatus("");
        System.out.printf("Total power draw: %.0f W%n", home.getPowerConsumption());
    }

}
