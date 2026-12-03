This project was developed as part of a Java programming assignment to explore the Java Thread model and its practical applications.

##Features

 -Displays the current date and time in HH:mm:ss dd-MM-yyyy format.
 -Uses two separate threads for updating and displaying the clock.
 -Demonstrates thread priorities.
 -Uses synchronization to safely access shared clock data.
 -Uses Java's LocalDateTime and DateTimeFormatter classes.
 -Continuously updates the clock in the console.

--

##How It Works

The application uses two threads

1. Background Updating Thread
  The background thread retrieves the current system date and time and updates the clock's stored value every second.

2. Clock Display Thread
  The display thread reads the stored date and time and prints it to the console every second.

The display thread is assigned a higher priority than the background updating thread.

Thread priorities are scheduling hints provided to the Java thread scheduler. They do not guarantee execution order or improved timekeeping accuracy.

--

##Concepts Learned

 -Creating and managing Java threads.
 -Implementing the Runnable interface.
 -Using thread priorities.
 -Synchronizing shared data between threads.
 -Handling thread interruption.
 -Formatting date and time using Java's Date and Time API.

--

##Project Structure 
<img width="238" height="103" alt="image" src="https://github.com/user-attachments/assets/e4014266-1312-46f8-8c14-a7e8b7e8efc8" />

--


<img width="933" height="642" alt="image" src="https://github.com/user-attachments/assets/704d3ff7-e19a-4153-a1d3-289678402d44" />


