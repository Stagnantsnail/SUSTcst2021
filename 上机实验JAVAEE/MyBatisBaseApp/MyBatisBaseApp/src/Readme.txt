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

2. 动态SQL
    [db.properties、resources/mybatis-config-example.xml、utils/MybatixUtils.java、test中的MybatisTest类]

3.Mybatis中表与表之间的关系
    一对一
    一对多
    多对多
    [相关表的SQL语句(Mybatis中表与表之间的关系.txt)、mapper包、po/*.java、test中的MybatisAssociatedTest类]


4.Mybatis Generatoret 用法：
    1)配置pom.xml,添加插件及依赖；
    2)创建配置文件GeneratoretMapper.xml；
    3)Intellij IDEA，添加一个mybatis-generator的执行配置:
        Name:   mybatis-generator
        Command line:   mybatis-generator:generate -e
    4)执行

 2021-05-15
