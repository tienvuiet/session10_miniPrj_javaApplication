package com.example.session9miniprj.reponsitory;

import com.example.session9miniprj.model.Resource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ResourceDao {
    public static List<Resource> resourceList = new ArrayList<>(
            Arrays.asList(
                    new Resource(
                            1,
                            "Laptop Dell Inspiron",
                            "laptop.jpg",
                            10
                    ),
                    new Resource(
                            2,
                            "Máy chiếu Epson",
                            "projector.jpg",
                            5
                    ),
                    new Resource(
                            3,
                            "Màn hình Samsung 24 inch",
                            "monitor.jpg",
                            8
                    ),
                    new Resource(
                            4,
                            "Board mạch Arduino Uno",
                            "arduino.jpg",
                            15
                    )
            )
    );
}
