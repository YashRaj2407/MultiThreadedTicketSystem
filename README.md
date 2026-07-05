# 🎟️ Event Ticket Booking System (Java Multithreading)

A simple Java console application that demonstrates **Multithreading**, **Thread Pool**, and **Synchronization using ReentrantLock** by simulating an event ticket booking system.

## 📌 Project Overview

This project allows multiple users to book tickets simultaneously. Each user is represented by a separate thread, and the ticket booking process is synchronized to prevent multiple users from booking the same ticket.

The application uses Java's **ExecutorService** to manage threads efficiently and **ReentrantLock** to ensure thread-safe access to the shared ticket counter.

---

## 🚀 Features

- Multiple users can book tickets simultaneously.
- Uses **Multithreading** with `Runnable`.
- Uses **ExecutorService** (Thread Pool).
- Thread-safe ticket booking using **ReentrantLock**.
- Prevents race conditions.
- Displays successful bookings and sold-out messages.

---

## 🛠️ Technologies Used

- Java
- Multithreading
- ExecutorService
- ReentrantLock
- OOP Concepts

---

## 📂 Project Structure

```
Event-Ticket-Booking-System/
│
├── Main.java
├── TicketBooking.java
├── TicketCounter.java
└── README.md
```

---

## 📖 How It Works

1. User enters the total number of tickets.
2. User enters the number of users.
3. A `TicketCounter` object stores available tickets.
4. Each user is created as a separate thread.
5. Threads are executed using an `ExecutorService`.
6. `ReentrantLock` ensures that only one thread books a ticket at a time.
7. Once tickets are sold out, remaining users receive a sold-out message.

---

## ▶️ Sample Input

```
Enter Total Tickets: 5
Enter Number of Users: 8
```

## ✅ Sample Output

```
User-1 successfully booked Ticket No. 5
User-2 successfully booked Ticket No. 4
User-3 successfully booked Ticket No. 3
User-4 successfully booked Ticket No. 2
User-5 successfully booked Ticket No. 1
User-6 could not book a ticket. Tickets Sold Out!
User-7 could not book a ticket. Tickets Sold Out!
User-8 could not book a ticket. Tickets Sold Out!
```

---

## 🧠 Concepts Demonstrated

- Java Threads
- Runnable Interface
- ExecutorService
- Thread Pool
- Synchronization
- ReentrantLock
- Shared Resources
- Object-Oriented Programming (OOP)

---

## 💡 Learning Objectives

This project helps understand:

- How multiple threads execute concurrently.
- How to protect shared resources from race conditions.
- Difference between normal execution and synchronized execution.
- Efficient thread management using thread pools.

---

## ▶️ How to Run

1. Clone the repository

```bash
git clone https://github.com/your-username/Event-Ticket-Booking-System.git
```

2. Open the project in your preferred Java IDE (IntelliJ IDEA, Eclipse, or VS Code).

3. Compile the Java files:

```bash
javac *.java
```

4. Run the application:

```bash
java Main
```

---

## 📸 Output

The program runs in the console and displays ticket booking status for each user.

<img width="605" height="247" alt="image" src="https://github.com/user-attachments/assets/2cacafbd-2490-4446-90ff-38263651ec49" />


---

## 👨‍💻 Author

**Yash Dhawale**

GitHub: https://github.com/YashRaj2407/MultiThreadedTicketSystem

---

## ⭐ If you found this project helpful, don't forget to give it a Star!
