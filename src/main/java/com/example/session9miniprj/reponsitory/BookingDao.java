package com.example.session9miniprj.reponsitory;

import com.example.session9miniprj.model.Booking;
import com.example.session9miniprj.model.Resource;
import com.example.session9miniprj.model.Student;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BookingDao {
    public static List<Booking> bookingList = new ArrayList<>(
            Arrays.asList(
                    new Booking(
                            1,
                            new Student(1, "Nguyễn Văn A", "a@gmail.com"),
                            new Resource(1, "Laptop Dell Inspiron", "laptop.jpg", 10),
                            2,
                            LocalDate.of(2026, 4, 20),
                            LocalDate.of(2026, 4, 25),
                            "Làm đồ án Java Web",
                            true // đã duyệt
                    ),
                    new Booking(
                            2,
                            new Student(2, "Trần Thị B", "b@gmail.com"),
                            new Resource(2, "Máy chiếu Epson", "projector.jpg", 5),
                            1,
                            LocalDate.of(2026, 4, 18),
                            LocalDate.of(2026, 4, 18),
                            "Thuyết trình nhóm",
                            false // chờ duyệt
                    ),
                    new Booking(
                            3,
                            new Student(3, "Lê Văn C", "c@gmail.com"),
                            new Resource(3, "Màn hình Samsung 24 inch", "monitor.jpg", 8),
                            3,
                            LocalDate.of(2026, 4, 22),
                            LocalDate.of(2026, 4, 28),
                            "Lập trình dự án",
                            true
                    ),
                    new Booking(
                            4,
                            new Student(4, "Phạm Thị D", "d@gmail.com"),
                            new Resource(4, "Board mạch Arduino Uno", "arduino.jpg", 15),
                            5,
                            LocalDate.of(2026, 4, 19),
                            LocalDate.of(2026, 4, 23),
                            "Nghiên cứu IoT",
                            false
                    )
            )
    );
}
