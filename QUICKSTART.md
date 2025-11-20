# Freelance ProjectBoard - Quick Start Guide

## How to Run the Application

### Option 1: Using Maven Command
```bash
mvn spring-boot:run
```

### Option 2: Using the Run Script (Windows)
Double-click `run.bat` or execute in command prompt:
```bash
run.bat
```

### Option 3: Build and Run JAR
```bash
mvn clean package
java -jar target/projectboard-1.0.0.jar
```

## Access Points

Once the application starts, you can access:

- **Main Application**: http://localhost:8080
- **H2 Database Console**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:projectboard`
  - Username: `sa`
  - Password: (leave blank)

## Quick Tour

1. **View Projects**: Navigate to http://localhost:8080 - you'll see 7 pre-loaded sample projects
2. **Create Project**: Click "Post New Project" button
3. **Filter Projects**: Use the filter section to narrow down projects
4. **View Details**: Click on any project card to see full details
5. **Submit Bid**: On a project detail page, click "Submit a Bid" (only for OPEN projects)
6. **View Bids**: See bid count and minimum bid on project cards, or view all bids

## Sample Data

The application includes:
- 7 projects across different categories (Web Development, Design, SEO, etc.)
- 9 bids from different freelancers
- Projects in different statuses (OPEN, ASSIGNED, CLOSED)

## Features to Try

### For Clients
✅ Post a new project  
✅ Edit existing projects  
✅ Change project status  
✅ View all bids on your project  
✅ Delete projects  

### For Freelancers
✅ Browse all projects  
✅ Filter projects by category, status, budget  
✅ Find projects with no bids  
✅ Submit competitive bids  
✅ View your bid along with others  

### Filtering Examples
- Filter by category: "Web Development"
- Filter by status: "OPEN"
- Filter by budget: Min $1000, Max $5000
- Show projects with ≤ 2 bids
- Show projects with no bids yet

## Stopping the Application

Press `Ctrl + C` in the terminal to stop the application.

## Need Help?

Refer to the comprehensive `README.md` for detailed documentation.

---

**Enjoy exploring the Freelance ProjectBoard! 🚀**
