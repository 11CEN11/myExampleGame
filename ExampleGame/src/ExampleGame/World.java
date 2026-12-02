package ExampleGame; 

public class World {
	
	public static Room buildWorld() {
		Room livingRoom = new Room("Living Room", false);
		Room office = new Room("Office", true);
		Room kitchen = new Room("Kitchen", false);
		Room bedroom = new Room("Bedroom", false);
		Room attic = new Room("Attic", true);
		Room garage = new Room("Garage", true);
		Item officekey = new OfficeKey();
		Item tool = new Tool();
		Item musicbox = new Item("musicBox", true);
		Item flashlight = new Item("flashlight", false);
		Item knife = new Item("knife", false);
		Item mysteriousorb = new Item("mysteriousOrb", true);
		Item safe = new Safe();
		Item dollar = new Item("dollar", false);
		NPC jotaro = new Jotaro();
		
		bedroom.addExit(attic, 4); //4 = up
		bedroom.addExit(livingRoom, 3); //3 = south
		bedroom.setRoomItem("office key", officekey);
		bedroom.setRoomItem("dollar", dollar);

		livingRoom.addExit(bedroom, 2); //2 = north
		livingRoom.addExit(office, 1); //1 = west
		livingRoom.addExit(kitchen, 0); //0 = east
		livingRoom.setRoomItem("tool", tool);
		livingRoom.setRoomItem("musicbox", musicbox);
		livingRoom.setRoomNPC("jotaro", jotaro);
		livingRoom.setRoomItem("dollar", dollar);
		
		attic.addExit(bedroom, 5); //5 = down
		
		kitchen.addExit(livingRoom, 1); //1 = west
		kitchen.addExit(garage, 3); //3 = south
		kitchen.setRoomItem("flashlight", flashlight);
		kitchen.setRoomItem("knife", knife);
		kitchen.setRoomItem("mysteriousorb", mysteriousorb);
		
		office.addExit(livingRoom, 0); //0 = east
		
		garage.addExit(kitchen, 2); //2 = north
		
		
		
		return livingRoom;
	}
	
	
}

