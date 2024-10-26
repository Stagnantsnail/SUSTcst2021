package com.example.demo;

import cn.hutool.json.JSONUtil;
import com.example.demo.Entity.userDetail;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.concurrent.Callable;

@SpringBootTest
class PtApplicationTests {

    @Test
    void contextLoads() {
        String s = JSONUtil.toJsonStr(new a(null,new b("123")));
        System.out.println(s);
        a s1 = JSONUtil.toBean(s, a.class);
        System.out.println(s1);
    }

    class a{
        private List<String> str;
        private b b;

        public List<String> getStr() {
            return str;
        }

        @Override
        public String toString() {
            return "a{" +
                    "str=" + str +
                    ", b=" + b +
                    '}';
        }

        public a(List<String> str, PtApplicationTests.b b) {
            this.str = str;
            this.b = b;
        }

        public void setStr(List<String> str) {
            this.str = str;
        }

        public PtApplicationTests.b getB() {
            return b;
        }

        public void setB(PtApplicationTests.b b) {
            this.b = b;
        }
    }
    class b{
        private String s;

        public String getS() {
            return s;
        }

        public void setS(String s) {
            this.s = s;
        }

        public b(String s) {
            this.s = s;
        }

        @Override
        public String toString() {
            return "b{" +
                    "s='" + s + '\'' +
                    '}';
        }
    }

}
