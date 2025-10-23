abstract class Room {
    private int roomNumber;
    private int maxPeople;
    private int pricePerNight;
    private boolean reserved;

    public Room(int roomNumber, int maxPeople, int pricePerNight, boolean reserved) {
        this.roomNumber = roomNumber;
        this.maxPeople = maxPeople;
        this.pricePerNight = pricePerNight;
        this.reserved = reserved;
    }

    public Room(int roomNumber, int pricePerNight) {
        this(roomNumber, (int) (1 + Math.random() * 4), pricePerNight, false);
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isReserved() {
        return reserved;
    }

    public void setReserved(boolean reserved) {
        this.reserved = reserved;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " №" + roomNumber + " | Мест: " + maxPeople + " | Цена: " + pricePerNight + " | Забронирована: " + reserved;
    }
}

abstract class ProRoom extends Room {
    public ProRoom(int roomNumber, int pricePerNight) {
        super(roomNumber, pricePerNight);
    }
}

class EconomyRoom extends Room {
    public EconomyRoom(int roomNumber, int pricePerNight) {
        super(roomNumber, pricePerNight);
    }
}

class StandardRoom extends ProRoom {
    public StandardRoom(int roomNumber, int pricePerNight) {
        super(roomNumber, pricePerNight);
    }
}

class LuxRoom extends ProRoom {
    public LuxRoom(int roomNumber, int pricePerNight) {
        super(roomNumber, pricePerNight);
    }
}

class UltraLuxRoom extends LuxRoom {
    public UltraLuxRoom(int roomNumber, int pricePerNight) {
        super(roomNumber, pricePerNight);
    }
}

interface RoomService<T extends Room> {
    void clean(T room);
    void reserve(T room);
    void free(T room);
}

class RoomAlreadyReservedException extends RuntimeException {
    public RoomAlreadyReservedException(String message) {
        super(message);
    }
}

class HotelRoomService implements RoomService<Room> {
    @Override
    public void clean(Room room) {
        System.out.println(room + " очищена.");
    }

    @Override
    public void reserve(Room room) {
        if (room.isReserved()) throw new RoomAlreadyReservedException("Комната уже забронирована: " + room);
        room.setReserved(true);
        System.out.println("Комната забронирована: " + room);
    }

    @Override
    public void free(Room room) {
        room.setReserved(false);
        System.out.println("Комната освобождена: " + room);
    }
}

public class Main {
    public static void main(String[] args) {
        RoomService<Room> service = new HotelRoomService();
        Room r1 = new EconomyRoom(101, 100);
        Room r2 = new StandardRoom(202, 250);
        Room r3 = new LuxRoom(303, 500);
        Room r4 = new UltraLuxRoom(404, 1000);

        service.clean(r1);
        service.reserve(r1);
        try {
            service.reserve(r1);
        } catch (RoomAlreadyReservedException e) {
            System.out.println(e.getMessage());
        }
        service.free(r1);
        service.reserve(r3);
        service.clean(r4);
    }
}
