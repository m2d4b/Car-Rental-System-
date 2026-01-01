
Car Rental System 

Project Overview
A comprehensive Java-based Car Rental Management System with graphical user interface (GUI) that allows customers to rent cars, employees to manage inventory, and includes XML payment history tracking. This system features enhanced functionality with payment recording and user management.
New Features in This Version
Key Enhancements:
1.	XML Payment History – All rental transactions saved to all_payments.xml
2.	Customer Tracking – Each rental associated with logged-in customer
3.	Improved Validation – Better input validation in employee panel
4.	Transaction Records – Complete payment history with timestamps
5.	Enhanced User Experience – More intuitive interface flows

System Features
Customer Features:
•	Registration: Create new customer accounts
•	Login: Secure authentication
•	Car Rental: Rent available cars for specified days
•	Return System: Return rented cars
•	Price Calculation: Automatic total price calculation
•	Personalized Experience: Welcome messages with customer name


Employee Features:
•	Secure Login: Separate employee authentication
•	Car Management: Add new cars to inventory
•	Inventory Control: Delete cars from system
•	Duplicate Prevention: Checks for existing car IDs
•	Real-time Updates: Immediate reflection of changes
Technical Features:
•	XML Export: All rentals generate XML records
•	Transaction Details: Customer name, car model, total paid, timestamp
•	Persistent Storage: Payment history saved to file
•	Complete Audit Trail: Every transaction logged
•	Data Validation: Comprehensive input checking


User Workflows
New Customer Journey:
1.	Click "Sign Up" from main menu
2.	Fill registration form (Name, Phone, Password)
3.	Click "Log In" with new credentials
4.	Browse available cars
5.	Enter Car ID and number of days
6.	Click "Rent" button
7.	View success message with total price
8.	Check all_payments.xml for transaction record



Existing Customer:
1.	Click "Log In" from main menu
2.	Enter credentials
3.	Browse and rent cars
4.	Return cars when done
5.	View payment history in XML file

Employee Workflow:
1.	Click "Only Employee" from main menu
2.	Enter employee credentials
3.	Add new cars (must have unique ID)
4.	Delete cars as needed
5.	Use "Back" button to return to main menu

Guest User:
1.	Click "List" from main menu
2.	View available cars
3.	Click "Log In" or "Sign Up" to rent



