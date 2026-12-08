# Java booking domain slice

Compile with JDK 21 using `javac -d out src/main/java/capstone/booking/BookingService.java src/main/java/capstone/booking/BookingServiceCheck.java`, then run `java -cp out capstone.booking.BookingServiceCheck`.

This is a standard-library domain slice with synchronized in-memory state. It demonstrates overlap validation, lifecycle and idempotency. It is not a full Spring/PostgreSQL/web application and is not safe across processes; a database constraint and transaction are required in production. The current workspace has Java 21 runtime but no `javac`, so compilation was not run here.
