# Vehicle Service Management System
Beginner-friendly Java Servlet + Maven WAR application for Apache Tomcat 10.1+.

## Features
- Demo admin login (`admin` / `admin123`)
- Add customer and vehicle details through service booking
- Book services: General Service, Oil Change, Full Service, General Repair, Brake Service
- Update status: Pending, In Progress, Completed
- View service history and estimated service charges

## Technology
Java 17, Maven, Jakarta Servlet 6.0, HTML/CSS, Tomcat 10.1+, AWS EC2 and Jenkins deployment compatible.

## No database
Records are held in Java in-memory collections. Data resets when the application/server restarts. Demo login credentials are for learning only, not production security.

## Run
1. Install JDK 17, Maven and Tomcat 10.1+.
2. In the project root run `mvn clean package`.
3. Copy `target/VehicleServiceManagement.war` to Tomcat's `webapps` folder.
4. Start Tomcat and open `http://localhost:8080/VehicleServiceManagement/`.
5. Login: username `admin`, password `admin123`.

## Jenkins
POM path: `pom.xml`; goals: `clean package`. WAR: `target/VehicleServiceManagement.war`.
