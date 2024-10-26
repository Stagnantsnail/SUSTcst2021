package com.example.demo.Service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.Entity.notice;
import com.example.demo.Result.result;
import org.springframework.beans.factory.annotation.Autowired;

public interface noticeService extends IService<notice> {
    result queryAllNotice(Long userId);

    result haveRead(Long id);
}
