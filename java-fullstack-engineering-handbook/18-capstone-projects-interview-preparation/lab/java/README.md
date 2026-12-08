# Java booking domain slice

With a JDK, compile/run from this directory:

```sh
javac -d out src/main/java/capstone/booking/BookingService.java src/main/java/capstone/booking/BookingServiceCheck.java
java -cp out capstone.booking.BookingServiceCheck
```

If `javac` is not on PATH but the Java source launcher and compiler module are present, run from the repository root:

```sh
java java-fullstack-engineering-handbook/18-capstone-projects-interview-preparation/lab/java/RunBookingChecks.java java-fullstack-engineering-handbook/18-capstone-projects-interview-preparation/lab/java/src/main/java/capstone/booking/BookingService.java java-fullstack-engineering-handbook/18-capstone-projects-interview-preparation/lab/java/src/main/java/capstone/booking/BookingServiceCheck.java
```

This is a standard-library domain slice with synchronized in-memory state. It demonstrates overlap validation, lifecycle and idempotency. It is not a full Spring/PostgreSQL/web application and is not safe across processes; a database constraint and transaction are required in production.
