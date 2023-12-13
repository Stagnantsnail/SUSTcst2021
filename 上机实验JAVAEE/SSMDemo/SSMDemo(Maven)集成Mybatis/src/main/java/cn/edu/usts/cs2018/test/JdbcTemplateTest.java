package cn.edu.usts.cs2018.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * @program: springmvcdemo
 * @description: JdbcTemplateTest
 * @author: Mr.Lu, DCE, USTS.
 * @create: 2020-04-16 13:54
 **/
public class JdbcTemplateTest {

    public static void main(String[] args) {
        ApplicationContext cxt =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        JdbcTemplate jdbcTemplate = (JdbcTemplate) cxt.getBean("jdbcTemplate");

        jdbcTemplate.execute(" CREATE TABLE account(" +
                                            "	id int PRIMARY KEY AUTO_INCREMENT," +
                                            "	name VARCHAR(50)," +
                                            "	balance int );"
                                        );

    }
}
