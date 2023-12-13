package com.example.demo.Service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.Entity.payment;
import com.example.demo.Result.result;

import javax.servlet.http.HttpServletResponse;

public interface paymentService extends IService<payment> {
    result collectMoney(Long actId);

    result queryAllPaymentData(Long actId, Long userId);

    result addPayment(payment payment);

    result queryFinishedPayment(Long actId, Long userId);

    result queryWaitingPayment(Long actId, Long userId);

    result pay(Long id);

    void export(Long actId, HttpServletResponse response);

    result remindPayment(Long actId, Long userId);
}
