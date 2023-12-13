package com.example.demo.Controller;

import com.example.demo.Entity.payment;
import com.example.demo.Result.result;
import com.example.demo.Service.paymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/paymentController")
public class paymentController {
    @Autowired
    private paymentService paymentService;

    @GetMapping("/collectMoney/{id}")
    public result collectMoney(@PathVariable("id") Long actId){
        return paymentService.collectMoney(actId);

    }
    @GetMapping("/queryAllPaymentData")
    public result queryAllPaymentData(Long actId,Long userId){
        return paymentService.queryAllPaymentData(actId,userId);

    }
    @PostMapping("/addPayment")
    public result addPayment(@RequestBody payment payment){
        return paymentService.addPayment(payment);

    }
    @GetMapping("/queryFinishedPayment")
    public result queryFinishedPayment(Long actId,Long userId){
        return paymentService.queryFinishedPayment(actId,userId);

    }
    @GetMapping("/queryWaitingPayment")
    public result queryWaitingPayment(Long actId,Long userId){
        return paymentService.queryWaitingPayment(actId,userId);
    }
    @GetMapping("/remindPayment")
    public result remindPayment(Long actId,Long userId){
        return paymentService.remindPayment(actId,userId);
    }
    @GetMapping("/pay/{id}")
    public result pay(@PathVariable("id") Long id){
        return paymentService.pay(id);

    }
    @GetMapping("/export/{actId}")
    public void export(@PathVariable("actId") Long actId, HttpServletResponse response){
        paymentService.export(actId,response);

    }
}
