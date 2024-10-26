package com.example.demo.Result;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class result {
    private int code;
    private String msg;
    private Object data;

    public static result fail(String msg){
        return new result(500,msg,null);
    }
    public static result fail(int code,String msg){
        return new result(code,msg,null);
    }
    public static result fail(){
        return new result(500,null,null);
    }
    public static result success(){
        return new result(200,null,null);
    }
    public static result success(Object data){
        return new result(200,null,data);
    }


}
