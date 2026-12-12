package vn.edu.sof3022.workshop.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import vn.edu.sof3022.workshop.service.WorkshopNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(WorkshopNotFoundException.class)
    public ModelAndView handleWorkshopNotFound(WorkshopNotFoundException exception) {
        ModelAndView modelAndView = new ModelAndView("error");
        modelAndView.addObject("errorTitle", "Không tìm thấy workshop");
        modelAndView.addObject("errorMessage", exception.getMessage());
        modelAndView.setStatus(HttpStatus.NOT_FOUND);
        return modelAndView;
    }

    @ExceptionHandler(Exception.class)
    public ModelAndView handleUnexpected(Exception exception) {
        ModelAndView modelAndView = new ModelAndView("error");
        modelAndView.addObject("errorTitle", "Có lỗi xảy ra");
        modelAndView.addObject("errorMessage", exception.getMessage());
        modelAndView.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        return modelAndView;
    }
}
