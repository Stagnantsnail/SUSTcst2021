package com.example.demo.Controller;

import com.example.demo.Result.result;
import com.example.demo.Service.noticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/noticeController")
public class noticeController {
    @Autowired
    private noticeService noticeService;

    @GetMapping("/queryMyNotice/{userId}")
    public result queryAllNotice(@PathVariable("userId") Long userId){
        return noticeService.queryAllNotice(userId);
    }
    @GetMapping("/haveRead/{id}")
    public result haveRead(@PathVariable("id") Long id){
        return noticeService.haveRead(id);
    }

}
