# CSSECDV - Security Services Application

A Java Swing-based security services management application with role-based access control, secure authentication, and database management features.

## Quick Start

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Windows operating system (for the provided batch file)

### Running the Application

1. **Clone or download** this repository to your local machine
2. **Navigate** to the project directory:
   ```
   cd "CSSECDV MP"
   ```
3. **Run the application** using the provided batch file via the command:
   ```
   .\run.bat
   ```

The batch file will automatically:
- Compile all Java source files
- Set up the correct classpath with SQLite JDBC driver
- Run the application

## Default User Accounts

The application comes with pre-configured user accounts for testing different role levels:

| Username | Password | Role | Access Level |
|----------|----------|------|--------------|
| `admin` | `qwerty1234` | Administrator (5) | Full access to all features |
| `manager` | `qwerty1234` | Manager (4) | Products, History, Logs |
| `staff` | `qwerty1234` | Staff (3) | Products, History |
| `client1` | `qwerty1234` | Client (2) | Products only |
| `client2` | `qwerty1234` | Client (2) | Products only |

## Role-Based Access Control

### Administrator (Role 5)
- **Users Management**: Create, edit, delete user accounts
- **Products Management**: Full CRUD operations on products
- **History Viewing**: View all transaction history
- **Logs Viewing**: Access system logs and audit trails
- **Navigation**: Can access all role-specific home pages

### Manager (Role 4)
- **Products Management**: Full CRUD operations on products
- **History Viewing**: View transaction history
- **Logs Viewing**: Access system logs
- **Navigation**: Can access Manager, Staff, and Client home pages

### Staff (Role 3)
- **Products Management**: Manage product inventory
- **History Viewing**: View transaction history
- **Navigation**: Can access Staff and Client home pages

### Client (Role 2)
- **Products Viewing**: Browse available products (read-only)
- **Navigation**: Can only access Client home page

## Project Structure

```
CSSECDV MP/
├── src/
│   ├── Controller/
│   │   ├── Main.java          # Application entry point
│   │   ├── SQLite.java        # Database operations
│   │   └── PasswordUtility.java # Password hashing utilities
│   ├── Model/
│   │   ├── User.java          # User data model
│   │   ├── Product.java       # Product data model
│   │   ├── History.java       # History data model
│   │   └── Logs.java          # Logs data model
│   └── View/
│       ├── Frame.java         # Main application frame
│       ├── Login.java         # Login panel
│       ├── Register.java      # Registration panel
│       ├── AdminHome.java     # Administrator dashboard
│       ├── ManagerHome.java   # Manager dashboard
│       ├── StaffHome.java     # Staff dashboard
│       ├── ClientHome.java    # Client dashboard
│       └── Mgmt*.java         # Management panels
├── build/                     # Compiled classes
├── database.db               # SQLite database file
├── sqlite-jdbc-3.23.1.jar   # SQLite JDBC driver
├── run.bat                   # Application launcher
└── README.md                 # This file
```

## 🛡️ Security Features

### Authentication
- **Password Hashing**: Uses SHA-256 with salt for secure password storage
- **Failed Login Tracking**: Accounts are locked after multiple failed attempts
- **Session Management**: Role-based navigation and access control

### Authorization
- **Role-Based UI**: Users only see features they have permission to access
- **Database-Level Security**: Proper user authentication before database operations
- **Navigation Restrictions**: UI elements are hidden based on user role

### Data Protection
- **SQLite Database**: Local database with structured tables
- **Input Validation**: Form validation and error handling
- **Audit Logging**: System events and user actions are logged

## Manual Compilation (Alternative)

If you prefer to compile manually or the batch file doesn't work:

1. **Compile the source code**:
   ```cmd
   javac -cp "sqlite-jdbc-3.23.1.jar" -d "build\classes" -sourcepath "src" "src\Controller\Main.java"
   ```

2. **Run the application**:
   ```cmd
   java -cp "build\classes;sqlite-jdbc-3.23.1.jar" Controller.Main
   ```

## Database

The application uses SQLite database with the following tables:

- **users**: User accounts with hashed passwords and roles
- **products**: Product inventory management
- **history**: Transaction and activity history
- **logs**: System logs and audit trails

The database is automatically created and populated with sample data on first run.

## Troubleshooting

### Common Issues

1. **"No suitable driver found for jdbc:sqlite"**
   - Ensure `sqlite-jdbc-3.23.1.jar` is in the project directory
   - Use the provided `run.bat` file which sets the correct classpath

2. **"Class not found" errors**
   - Make sure all source files are compiled using the batch file
   - Check that the `build/classes` directory exists

3. **Database access errors**
   - Ensure the application has write permissions in the project directory
   - The database file will be created automatically if it doesn't exist

4. **UI not responding**
   - Close and restart the application
   - Check for any error messages in the console

### Getting Help

If you encounter issues:
1. Check the console output for error messages
2. Ensure you're using the correct default credentials
3. Try deleting `database.db` to reset the database
4. Verify Java is properly installed and accessible

## Development Notes

- Built with Java Swing for the GUI
- Uses SQLite for local data storage
- Implements MVC (Model-View-Controller) architecture
- Features secure password hashing and role-based access control
- Designed for Windows environment (batch file)


**Note**: This application is designed for educational purposes and demonstrates secure coding practices for desktop applications.
