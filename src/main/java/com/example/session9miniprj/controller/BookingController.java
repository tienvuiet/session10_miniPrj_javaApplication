package com.example.session9miniprj.controller;


import com.example.session9miniprj.dto.BookingDTO;
import com.example.session9miniprj.model.Booking;
import com.example.session9miniprj.model.Resource;
import com.example.session9miniprj.model.Student;
import com.example.session9miniprj.reponsitory.BookingDao;
import com.example.session9miniprj.reponsitory.ResourceDao;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/booking")
public class BookingController {
    @GetMapping("/list")
    public String bookingList(Model model){
        model.addAttribute("bookings", BookingDao.bookingList);
        return "booking-list";
    }

    @GetMapping("/formBooking")
    public String formCreateBooking(
            @RequestParam("resourceId") Integer resourceId,
            Model model
    ){
        // tìm resource
        Resource resource = ResourceDao.resourceList.stream()
                .filter(r -> r.getId().equals(resourceId))
                .findFirst()
                .orElse(null);

        // tạo DTO và set resourceId
        BookingDTO bookingDTO = new BookingDTO();
        bookingDTO.setResourceId(resourceId);

        model.addAttribute("bookingDTO", bookingDTO);
        model.addAttribute("resource", resource);

        return "form-create-booking";
    }
    @PostMapping("/handle-submit-booking")
    public String handleSubmit(
           @Valid @ModelAttribute(name = "bookingDTO")  BookingDTO bookingDTO,
           BindingResult result,
           Model model
    ){
        if (result.hasErrors()){
            if (result.hasErrors()) {

                Resource resource = ResourceDao.resourceList.stream()
                        .filter(r -> r.getId().equals(bookingDTO.getResourceId()))
                        .findFirst()
                        .orElse(null);

                model.addAttribute("resource", resource);

                return "form-create-booking";
            }
        }

        Student student = new Student(
                bookingDTO.getStudentId(),
                bookingDTO.getStudentName(),
                bookingDTO.getEmail()
        );
        Resource resource = ResourceDao.resourceList.stream()
                        .filter(r -> r.getId().equals(bookingDTO.getResourceId()))
                                .findFirst().orElse(null);
        Booking newBooking = new Booking(
                BookingDao.bookingList.size() + 1,
                student,
                resource,
                bookingDTO.getQuantity(),
                bookingDTO.getBorrowDate(),
                bookingDTO.getReturnDate(),
                bookingDTO.getReason(),
                false // mặc định chưa duyệt
        );

        BookingDao.bookingList.add(newBooking);

        return "redirect:/resources";
    }
}
