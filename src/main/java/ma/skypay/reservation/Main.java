package ma.skypay.reservation;

import ma.skypay.reservation.enums.RoomType;
import ma.skypay.reservation.service.Service;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Main {

    public static void main(String[] args) {

        Service service = new Service();

        try {
            service.setRoom(1, RoomType.STANDARD, 1000);
            service.setRoom(2, RoomType.JUNIOR, 2000);
            service.setRoom(3, RoomType.MASTER, 3000);


            service.setUser(1, 5000);
            service.setUser(2, 10000);

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            Date d1 = sdf.parse("30/06/2026");
            Date d2 = sdf.parse("07/07/2026");
            Date d3 = sdf.parse("08/07/2026");
            Date d4 = sdf.parse("09/07/2026");

            try {
                service.bookRoom(1, 2, d1, d2);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            try {
                service.bookRoom(1, 2, d2, d1);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            try {
                service.bookRoom(1, 1, d2, d3);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            try {
                service.bookRoom(2, 1, d2, d4);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            try {
                service.bookRoom(2, 3, d2, d3);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            service.setRoom(1, RoomType.STANDARD, 10000);

            System.out.println("\n===== FINAL STATE =====\n");
            service.printAll();
            System.out.println("\n===== USERS =====\n");
            service.printAllUsers();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
