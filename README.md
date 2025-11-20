# Freelance ProjectBoard

## Advanced Java Programming - Set 1

A comprehensive web application built with **Spring Boot MVC**, **Spring Data JPA/Hibernate**, and **Thymeleaf** for managing freelance projects and bidding.

---

## 📋 Features

### Part A: Project Management
- ✅ **Full CRUD Operations** on freelance projects
- ✅ **Project Fields**:
  - Title
  - Category
  - Budget (with validation)
  - Deadline (must be future date)
  - Description
  - Client Email
  - Posted On (auto-generated timestamp)
  - Status (OPEN/ASSIGNED/CLOSED)

- ✅ **Advanced Filtering**:
  - Filter by Category
  - Filter by Status
  - Filter by Budget Range (min/max)
  - Combine multiple filters

- ✅ **Project Views**:
  - List view with all projects
  - Detailed view for each project
  - Create/Edit forms with validation

### Part B: Bidding System
- ✅ **Bid Submission**:
  - Freelancers can submit bids with amount and message
  - One bid per freelancer per project (enforced by database constraint)
  - Validation for all bid fields

- ✅ **Bid Management**:
  - Display bid count on project list
  - Show minimum bid amount
  - View all bids for a project (sorted by amount)
  - Auto-generated submission timestamp

- ✅ **Status-Based Restrictions**:
  - Only OPEN projects accept new bids
  - ASSIGNED and CLOSED projects prevent new bid submissions
  - Clear UI indication of bid acceptance status

- ✅ **Bid Filtering**:
  - Filter projects with "no bids yet"
  - Filter projects with "≤ N bids"
  - Combine bid filters with other filters

---

## 🛠️ Technology Stack

- **Java 17**
- **Spring Boot 3.1.5**
  - Spring Web MVC
  - Spring Data JPA
  - Spring Boot Validation
- **Hibernate ORM**
- **H2 Database** (in-memory)
- **Thymeleaf** template engine
- **Bootstrap 5.3** for responsive UI
- **Bootstrap Icons**
- **Lombok** (reduces boilerplate)
- **Maven** build tool

---

## 📁 Project Structure

```
freelans/
├── src/
│   ├── main/
│   │   ├── java/com/freelance/projectboard/
│   │   │   ├── config/
│   │   │   │   └── DataInitializer.java         # Sample data loader
│   │   │   ├── controller/
│   │   │   │   ├── HomeController.java          # Home redirect
│   │   │   │   ├── ProjectController.java       # Project CRUD & filters
│   │   │   │   └── BidController.java           # Bid management
│   │   │   ├── dto/
│   │   │   │   └── ProjectWithBidStats.java     # Statistics DTO
│   │   │   ├── model/
│   │   │   │   ├── Project.java                 # Project entity
│   │   │   │   ├── Bid.java                     # Bid entity
│   │   │   │   └── ProjectStatus.java           # Status enum
│   │   │   ├── repository/
│   │   │   │   ├── ProjectRepository.java       # Project data access
│   │   │   │   └── BidRepository.java           # Bid data access
│   │   │   ├── service/
│   │   │   │   ├── ProjectService.java          # Project business logic
│   │   │   │   └── BidService.java              # Bid business logic
│   │   │   └── FreelanceProjectBoardApplication.java  # Main app
│   │   └── resources/
│   │       ├── templates/
│   │       │   ├── projects/
│   │       │   │   ├── list.html                # Project list view
│   │       │   │   ├── detail.html              # Project detail view
│   │       │   │   └── form.html                # Project create/edit form
│   │       │   ├── bids/
│   │       │   │   ├── form.html                # Bid submission form
│   │       │   │   └── list.html                # All bids view
│   │       │   └── layout.html                  # Base layout template
│   │       └── application.properties           # Application config
│   └── test/                                     # Test files
└── pom.xml                                       # Maven dependencies
```

---

## 🚀 Getting Started

### Prerequisites
- **Java 17** or higher
- **Maven 3.6+** (or use Maven wrapper)

### Installation & Running

1. **Clone or navigate to the project directory**:
   ```bash
   cd c:\Users\Dell\Downloads\freelans
   ```

2. **Build the project**:
   ```bash
   mvn clean install
   ```

3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**:
   - Main Application: http://localhost:8080
   - H2 Database Console: http://localhost:8080/h2-console
     - JDBC URL: `jdbc:h2:mem:projectboard`
     - Username: `sa`
     - Password: (leave blank)

---

## 📖 Usage Guide

### For Clients (Project Owners)

1. **Post a New Project**:
   - Click "Post New Project" button
   - Fill in all required fields:
     - Title (3-200 characters)
     - Category (Web Development, Design, etc.)
     - Budget (must be > 0)
     - Deadline (must be future date)
     - Description (10-2000 characters)
     - Your email
   - Click "Create Project"

2. **Manage Your Projects**:
   - View all projects in the list
   - Click on a project to see details
   - Edit project information (click "Edit Project")
   - Change project status (OPEN → ASSIGNED → CLOSED)
   - Delete projects if needed

3. **Review Bids**:
   - View bid count and minimum bid on project cards
   - See recent bids in the project detail page
   - Click "View All Bids" to see complete list
   - Bids are sorted by amount (lowest first)

### For Freelancers (Bidders)

1. **Browse Projects**:
   - View all available projects
   - Use filters to find projects matching your skills
   - Filter by category, status, budget range
   - See projects with no bids or limited bids

2. **Submit a Bid**:
   - Open a project detail page
   - Click "Submit a Bid" (only for OPEN projects)
   - Enter your email
   - Enter your bid amount
   - Write a compelling proposal (10-1000 characters)
   - Click "Submit Bid"

3. **Bid Restrictions**:
   - Can submit only ONE bid per project
   - Can only bid on OPEN projects
   - Cannot bid on ASSIGNED or CLOSED projects

### Filtering Projects

**Available Filters**:
- **Category**: Select from available categories
- **Status**: OPEN, ASSIGNED, or CLOSED
- **Budget Range**: Set minimum and/or maximum budget
- **Max Bids**: Show projects with ≤ N bids
- **No Bids Only**: Show only projects with zero bids

**How to Use**:
1. Select your filter criteria
2. Click "Apply Filters"
3. Click "Clear Filters" to reset

---

## 🗄️ Database Schema

### Projects Table
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | Primary Key, Auto-increment |
| title | VARCHAR(200) | NOT NULL |
| category | VARCHAR(100) | NOT NULL |
| budget | DECIMAL(10,2) | NOT NULL, > 0 |
| deadline | DATE | NOT NULL, Future date |
| description | VARCHAR(2000) | NOT NULL |
| client_email | VARCHAR(255) | NOT NULL, Valid email |
| posted_on | TIMESTAMP | NOT NULL, Auto-generated |
| status | VARCHAR(20) | NOT NULL, Enum |

### Bids Table
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | Primary Key, Auto-increment |
| bid_amount | DECIMAL(10,2) | NOT NULL, > 0 |
| message | VARCHAR(1000) | NOT NULL |
| freelancer_email | VARCHAR(255) | NOT NULL, Valid email |
| submitted_at | TIMESTAMP | NOT NULL, Auto-generated |
| project_id | BIGINT | Foreign Key → Projects |

**Unique Constraint**: (project_id, freelancer_email) - ensures one bid per freelancer per project

---

## 🎯 Key Features Implementation

### 1. **CRUD Operations**
- Create: POST `/projects`
- Read: GET `/projects`, GET `/projects/{id}`
- Update: POST `/projects/{id}`
- Delete: POST `/projects/{id}/delete`

### 2. **Advanced Filtering**
Repository query methods:
- `findByFilters()` - combines category, status, budget filters
- `findProjectsWithNoBids()` - projects with 0 bids
- `findProjectsWithBidsLessThanOrEqual()` - projects with ≤ N bids

### 3. **Bidding System**
- One bid per freelancer (database constraint)
- Status validation (only OPEN projects)
- Automatic timestamp generation
- Bid statistics calculation

### 4. **Responsive UI**
- Bootstrap 5 responsive design
- Mobile-friendly layout
- Interactive forms with validation
- Flash messages for user feedback

---

## 📊 Sample Data

The application comes pre-loaded with:
- **7 sample projects** across various categories
- **9 sample bids** from different freelancers
- Projects in different statuses (OPEN, ASSIGNED, CLOSED)

---

## 🔧 Configuration

Edit `src/main/resources/application.properties` to customize:
- Server port (default: 8080)
- Database settings
- JPA/Hibernate settings
- Logging levels

---

## 🧪 Testing

### Manual Testing Scenarios

1. **Create Project**:
   - Valid data → Success
   - Invalid email → Validation error
   - Past deadline → Validation error
   - Budget = 0 → Validation error

2. **Submit Bid**:
   - First bid → Success
   - Second bid from same email → Error
   - Bid on ASSIGNED project → Error
   - Bid on CLOSED project → Error

3. **Filters**:
   - Single filter → Filtered results
   - Multiple filters → Combined results
   - No matches → Empty message

---

## 📝 API Endpoints

### Project Endpoints
| Method | URL | Description |
|--------|-----|-------------|
| GET | `/` | Redirect to projects |
| GET | `/projects` | List all projects (with filters) |
| GET | `/projects/{id}` | View project details |
| GET | `/projects/new` | Show create form |
| POST | `/projects` | Create new project |
| GET | `/projects/{id}/edit` | Show edit form |
| POST | `/projects/{id}` | Update project |
| POST | `/projects/{id}/status` | Update status |
| POST | `/projects/{id}/delete` | Delete project |

### Bid Endpoints
| Method | URL | Description |
|--------|-----|-------------|
| GET | `/bids/new?projectId={id}` | Show bid form |
| POST | `/bids?projectId={id}` | Submit bid |
| GET | `/bids/project/{id}` | View all bids |
| POST | `/bids/{id}/delete` | Delete bid |

---

## 🎨 UI Screenshots

The application features:
- **Modern Bootstrap 5 design**
- **Responsive card layouts**
- **Color-coded status badges**
- **Interactive filters**
- **Hover effects on cards**
- **Professional forms with validation**

---

## 🔒 Validation Rules

### Project Validation
- Title: 3-200 characters
- Category: 1-100 characters
- Budget: > 0
- Deadline: Must be future date
- Description: 10-2000 characters
- Email: Valid email format

### Bid Validation
- Bid Amount: > 0
- Message: 10-1000 characters
- Email: Valid email format
- Project must be OPEN
- One bid per freelancer per project

---

## 🚦 Business Rules

1. **Project Status Flow**:
   - New projects start as OPEN
   - Can change: OPEN → ASSIGNED → CLOSED
   - Any status can be set manually by admin

2. **Bid Acceptance**:
   - OPEN: ✅ Accepts bids
   - ASSIGNED: ❌ No new bids
   - CLOSED: ❌ No new bids

3. **Bid Uniqueness**:
   - Each freelancer can bid only once per project
   - Enforced at database level

---

## 👨‍💻 Development Notes

- **JPA Relationships**: OneToMany (Project → Bids)
- **Cascade Operations**: ALL with orphanRemoval
- **Fetch Strategy**: LAZY loading for performance
- **Lombok Annotations**: Reduces boilerplate by 70%
- **Query Methods**: Custom JPQL for complex filters
- **Validation**: Bean Validation (JSR 303)
- **Auto-timestamps**: @CreationTimestamp for auditability

---

## 📚 Learning Outcomes

This project demonstrates:
1. ✅ Spring Boot MVC architecture
2. ✅ Spring Data JPA repository pattern
3. ✅ Hibernate ORM with relationships
4. ✅ Thymeleaf server-side rendering
5. ✅ Bean Validation
6. ✅ RESTful URL design
7. ✅ Database constraints
8. ✅ JPQL custom queries
9. ✅ Service layer separation
10. ✅ Bootstrap responsive design

---

## 🐛 Troubleshooting

**Issue**: Application won't start
- **Solution**: Ensure Java 17+ is installed and JAVA_HOME is set

**Issue**: Port 8080 already in use
- **Solution**: Change port in `application.properties`: `server.port=8081`

**Issue**: Validation errors not showing
- **Solution**: Check browser console and ensure Bootstrap JS is loaded

**Issue**: Database data not persisting
- **Solution**: H2 is in-memory; data resets on restart (by design)

---

## 📄 License

Educational project for Advanced Java Programming course.

---

## 👤 Author

**Advanced Java Programming - Set 1**  
Freelance ProjectBoard Application

---

## 🎓 Assignment Requirements Met

### Part A ✅
- [x] Spring Boot MVC setup
- [x] Spring Data JPA / Hibernate integration
- [x] Project entity with all required fields
- [x] CRUD operations (Create, Read, Update, Delete)
- [x] List view with project cards
- [x] Detail view for individual projects
- [x] Filters by category
- [x] Filters by status
- [x] Filters by budget range
- [x] Combined filtering support

### Part B ✅
- [x] Bid entity with required fields
- [x] One-to-Many relationship (Project → Bids)
- [x] Bid submission form
- [x] One bid per freelancer constraint
- [x] Bid count display on project list
- [x] Minimum bid display
- [x] Prevent bids when status is ASSIGNED
- [x] Prevent bids when status is CLOSED
- [x] Filter by "no bids yet"
- [x] Filter by "≤ N bids"
- [x] All bids view sorted by amount

---

## 🚀 Next Steps (Optional Enhancements)

- Add user authentication (Spring Security)
- Implement pagination for large datasets
- Add email notifications
- Export projects/bids to PDF/Excel
- Add REST API endpoints
- Implement file upload for project attachments
- Add real-time bid updates (WebSocket)
- Implement payment integration
- Add rating and review system

---

**Happy Coding! 🎉**
