DLSL Hotel Management System
The DLSL Hotel Management Program is a Java console application that simulates a hotel's front-desk operations. It supports three user roles  Client, Receptionist, and Manager  each with their own set of privileges. Clients can register an account and make room reservations, choosing from four facility types, optional meal add-ons, and a partial or full payment plan. Receptionists can view, sort, filter, and check in reservations. Managers have full control, including the ability to cancel reservations. All data is persisted locally using plain pipe-delimited text files (CLIENT.txt, RESERVE.txt, CHECKED-IN.txt, CANCELLED.txt), meaning no database setup is required.
AUTHORS
Developed by: Lanto, Malaluan, Raymundo
Overview
This project simulates a real-world hotel system using text files as a database.
It demonstrates core programming concepts such as:
* File handling
* Input validation (Regex)
* Modular programming
* Role-based access control
It is designed for academic use and showcases how a functional system can be built without external frameworks or databases.
Prerequisites
* Java Development Kit (JDK) 8 or higher
* Compatible with Windows 10/11, macOS, or any Linux distribution with a JDK installed
* A terminal or command prompt (e.g., Command Prompt, PowerShell, Terminal, or an IDE like IntelliJ IDEA / Eclipse)
* No external libraries or frameworks required — uses the Java standard library only


Installing
* Download or clone the source file finalsTrial3.java to a local directory of your choice
* No additional modifications to files or folders are needed — the program will automatically create the required .txt data files (CLIENT.txt, RESERVE.txt, CHECKED-IN.txt, CANCELLED.txt) in the same directory on first run
Tech Stack
* Language: Java
* Libraries:
   * java.util
   * java.io
   * Java.util.regex
Executing the Program
* Open a terminal and navigate to the folder containing finalsTrial3.java
* Compile the program:
* javac finalsTrial3.java
Run the compiled program:
* java finalsTrial3
Select a user type from the main menu:
* Enter 1 for Client — register an account or make a reservation
* Enter 2 for Receptionist — use password reception123 to access check-in and reservation tools
* Enter 3 for Manager — use password manager123 to access full management controls
* Enter 0 to exit the program
Features
* Client registration system
* Reservation management
* Automatic ID generation
* Payment and balance tracking
* Check-in and cancellation system
* Sorting and filtering of records
* Role-based system:
   * Client
   * Receptionist
   * Manager
User Roles
Client
* Register — Create a new client account with name, address, contact number, and email.
* Make a Reservation — Book a room facility, choose meal options, and select a payment plan.
Receptionist (Password: reception123)
* View clients/reservations
* Sort and filter data
* Check-in guests
Manager (Password: manager123)
* View all registered clients
* View, sort, and filter reservations
* View checked-in guests
* Cancel reservations
Folder and File Overview
Program File
* finalsTrial3.java 
Data Files
File Name
	Description
	CLIENT.txt
	Client records
	RESERVE.txt
	Reservation data
	CHECKED-IN.txt
	Checked-in guests
	CANCELLED.txt
	Cancelled reservations
	File Relationships
* CLIENT.txt  - linked via Client ID
* RESERVE.txt -  central transaction file
* CHECKED-IN.txt - derived from reservations
* CANCELLED.txt - stores removed reservations


Data Files
All records are stored as pipe-delimited (|) text files in the working directory. 
CLIENT.txt - Registered client records 
Variable
	Description
	ClientID
	Unique ID (C0001)
	FullName
	Client name
	Address
	Client address
	ContactNumber
	Phone number
	Email
	Email address
	

Client Record Format
ClientID | Full Name | Address | Contact Number | Email Address
RESERVE.txt - All reservations (active, cancelled, checked-in) 


Variable
	Description
	ReservationNo
	Unique ID (TR0001)
	ClientID
	Linked client
	FullName
	Client name
	ReservationDate
	YYYY/MM/DD
	FacilityName
	Room type
	Guests
	Number of guests
	Units
	Rooms reserved
	Lunch
	true/false
	Dinner
	true/false
	TotalCost
	Total price
	PaidAmount
	Amount paid
	Balance
	Remaining
	PaymentStatus
	PAID_IN_FULL / WITH_BALANCE
	CheckInStatus
	NOT_CHECKED_IN / CHECKED-IN / CANCELLED
	





Reservation Record Format
ReservationNo | ClientID | Full Name | Date | Facility | Guests | Units | Lunch | Dinner | Total | Paid | Balance | PaymentStatus | CheckInStatus
Pricing Logic
Facilities
Type
	Price
	Max Pax
	Single
	1500
	2
	Double
	2000
	3
	King
	3000
	4
	Suite
	4000
	6
	Additional Costs
* Extra Person: ₱500
* Lunch: ₱250/person
* Dinner: ₱350/person
Payment Options
* 30%
* 50%
* Full Payment
Validation
* Regex:
   * Email
   * Contact number
   * Date format
* Input validation loops
Processing
* Auto-generated IDs
* Cost calculations
* Status tracking
Storage
* Text files using:
   * FileWriter
   * BufferedReader
Documentation Purpose
This README ensures:
* Clear understanding of the system
* Reusability of data structure
* Easy onboarding for new developers
* Alignment with good documentation practices