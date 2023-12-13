一、 MyBatis基础示例

1.使用SqlSessionFactory实现增、删、改、查，Mybatis核心对象
 [customer.sql、resources/mybatis-config.xml、mapper/CustomerMapper.xml、po/Customer.java、test中的AppTest类]
(1)pom.xml中的依赖：
    <!-- mysql驱动包 -->
    <dependency>
      <groupId>mysql</groupId>
      <artifactId>mysql-connector-java</artifactId>
      <version>8.0.15</version>
    </dependency>

    <!--mybatis依赖 -->
    <dependency>
      <groupId>org.mybatis</groupId>
      <artifactId>mybatis</artifactId>
      <version>3.5.1</version>
    </dependency>

(2)pom.xml中修改<build/>节点，实现Mapper文件的部署
 <build>
    <!-- src\main\java\目录下的配置文件（.xml）和资源文件(.properties)编译时拷贝到target目录下。 -->
    <resources>
      <resource>
        <directory>src/main/resources</directory>
      </resource>
      <resource>
        <directory>src/main/java</directory>
        <includes>
          <include>**/*.xml</include>
        </includes>
        <filtering>false</filtering>
      </resource>
    </resources>

    ....

</build>

2. 动态SQL示例
    [db.properties、resources/mybatis-config-example.xml、utils/MybatixUtils.java、test中的MybatisTest类]

3.Mybatis中表与表之间的关系示例
    一对一
    一对多
    多对多
    [相关表的SQL语句(Mybatis中表与表之间的关系.txt)、mapper包、po/*.java、test中的MybatisAssociatedTest类]

可能存在问题：
1、错误信息：数据库使用MySQL8时，会有：
    Cause: java.sql.SQLException: The server time zone value 'ÖÐ¹ú±ê×¼Ê±¼ä' is unrecognized or represents more than one time zone.
解决：修改配置中的url为
    <property name="url" value="jdbc:mysql://localhost:3306/mybatis?useUnicode=true&amp;characterEncoding=UTF-8&amp;useSSL=false&amp;serverTimezone=Asia/Shanghai" />
注意"useUnicode=true&characterEncoding=UTF-8"中的"&"，要用转义符"&amp;"
如果是通过properties文件的配置，可以不用修改直接用"&"。

2、错误信息：Error querying database.  Cause: java.lang.IllegalArgumentException: Mapped Statements collection does not contain value for cn.edu.usts.cs.mapper.CustomerMapper.findCustomerById
解决：Mapper.xml文件没有在核心配置文件的<mappers>中配置,或路径错误。


二、 Spring+MyBatis示例

(1) DAO测试类DaoTest.java
(2) Mybatis核心配置中的Mapper文件：
       <mappers>
             <mapper resource="cn/edu/usts/eie/model/CustomerMapper.xml" />
       </mappers>
(3)其他相关文件：  cn.edu.usts.cs.* ; applicationContext.xml; mybatis-config.xml;

(4)Spring事务：TransactionTest.java

代码结构与测试
1、传统DAO
CustomerDaoTest类中
   findCustomerByIdDaoTest()方法
	调用CustomerDaoImpl类对象(见上面的注解@Repository("customerDao"))，
	映射接口文件在cn/edu/usts/cs/model；

2、Mapper接口

CustomerDaoTest类中
  Mapper接口文件：
	cn/edu/usts/cs/mapper/CustomerMapper.java
  Mapper映射接口文件：
	cn/edu/usts/cs/mapper/CustomerMapper.xml;
  通过Mapper接口直接访问：
	findCustomerByIdMapperTest()方法
  通过Service访问：
	findCustomerByIdTest()方法，其DAO是Mapper接口cn/edu/usts/cs/mapper/CustomerMapper.java。

3、Spring事务
  TransactionTest类

