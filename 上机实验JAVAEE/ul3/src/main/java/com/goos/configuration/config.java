package com.goos.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

//@ComponentScan(basePackages={"com.goos"})//要扫描的包
//@PropertySource({"classpath:jdbc.properties"})//从哪个properties文件中取值
//@Configuration
public class config {
    @Value("${jdbc.driverClass}")//value注解代表把文件中的值赋值给此变量
    private String driver;

    @Value("${jdbc.url}")
    private String url;

    @Value("${jdbc.username}")
    private String user;

    @Value("${jdbc.password}")
    private String password;


    @Bean
    public JdbcTemplate jdbcTemplate(){
        DriverManagerDataSource driverManagerDataSource = new DriverManagerDataSource();
        driverManagerDataSource.setDriverClassName(driver);
        driverManagerDataSource.setUrl(url);
        driverManagerDataSource.setUsername(user);
        driverManagerDataSource.setPassword(password);
        return new JdbcTemplate(driverManagerDataSource);
    }
}
