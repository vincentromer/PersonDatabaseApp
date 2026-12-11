# Setup
To connect the application to your SQL database, you need to first make sure to add your database's JDBC driver as a dependency. I used MariaDB
so it is already added as a dependency, but if you use another database you will need to find and add the driver for it.   

After you've done that you have to create an application.properties file under src/main/resources.
Then you need to append the following properties and replace the placeholders with actual values:
```properties
spring.application.name=<The name of your application>
spring.datasource.url=<The JDBC url of your database>
spring.datasource.username=<The username of your SQL database user>
spring.datasource.password=<The password of your SQL database user>
spring.jpa.hibernate.ddl-auto=update
```
