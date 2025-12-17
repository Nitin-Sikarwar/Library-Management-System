# Library Management System

A complete Core Java console-based Library Management System built with Maven.

## Features

### Book Management (CRUD)
- Add, Update, Delete Books
- View single book or all books
- Search books by title/author
- Track book availability

### Member Management (CRUD)
- Add, Update, Delete Members
- View single member or all members
- Unique member ID validation

### Borrow & Return System
- Issue books to members
- Return books with date tracking
- Maintain complete borrow history
- Automatic availability management

### Fine Calculation
- ₹10 per day fine for overdue returns
- 14-day borrowing period
- Individual member fine calculation
- Complete fine reporting

## Project Structure

```
LibraryManagementSystem/
├── src/main/java/com/lms/
│   ├── Main.java
│   ├── models/
│   │   ├── Book.java
│   │   ├── Member.java
│   │   └── BorrowRecord.java
│   ├── services/
│   │   ├── BookService.java
│   │   ├── MemberService.java
│   │   ├── BorrowService.java
│   │   └── FineService.java
│   └── utils/
│       └── InputUtil.java
├── pom.xml
└── README.md
```

## How to Run

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Running the Application

1. Navigate to the project directory:
```bash
cd LibraryManagementSystem
```

2. Compile and run using Maven:
```bash
mvn clean compile exec:java
```

### Alternative Running Methods

1. Compile only:
```bash
mvn clean compile
```

2. Run with Java directly:
```bash
java -cp target/classes com.lms.Main
```

## Usage

The application provides a console-based menu system with the following main options:

1. **Book Management** - Add, update, delete, view, and search books
2. **Member Management** - Manage library members
3. **Borrow/Return Books** - Handle book transactions
4. **Calculate Fine** - Generate fine calculations and reports
5. **Exit Program** - Close the application

## Technical Details

- **Storage**: In-memory ArrayLists (no database)
- **Architecture**: Clean OOP design with service layer pattern
- **Input Validation**: Safe input handling with InputUtil
- **Error Handling**: Comprehensive validation and error messages
- **Date Management**: Java 8 LocalDate for borrow/return tracking

## Sample Workflow

1. Add books to the library
2. Register members
3. Borrow books to members
4. Return books (with automatic fine calculation for late returns)
5. Generate fine reports

The system prevents duplicate IDs, validates book availability, and maintains complete transaction history.