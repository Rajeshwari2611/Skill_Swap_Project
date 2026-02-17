SkillSwap project is a Java desktop application with MySQL backend, let’s outline the information and features for each frame so it becomes a full-fledged “major project” for CSE students. I’ll break it down frame by frame.

1. LoginFrame

Purpose: Authenticate users before allowing access to the dashboard.

Inputs:

Email

Password

Buttons:

Login

Register (opens RegisterFrame)

Validations:

Check if fields are empty

Show error if email/password mismatch

Optional Features:

“Forgot Password” link

Remember Me checkbox

2. RegisterFrame

Purpose: Allow new users to create an account.

Inputs:

Name

Email

Password

Skills (text/checkbox list of skills)

City / Location

Buttons:

Register (save to DB)

Back to Login

Validations:

Check empty fields

Validate email format

Check password strength

Avoid duplicate email (unique constraint)

3. DashboardFrame

Purpose: Central hub after login, shows menus for all actions.

Features / Buttons:

Profile → opens ProfileFrame

Add Service → opens AddServiceFrame

View Services → opens ViewServiceFrame

Feedback → opens FeedbackFrame

Logout

Optional Features:

Welcome label with user name

Show recent requests or notifications

4. ProfileFrame

Purpose: View and update logged-in user details.

Inputs/Fields:

Name (read-only or editable)

Email (read-only)

Skills (editable)

City / Location (editable)

Profile Photo (optional, JFileChooser to upload)

Buttons:

Save / Update Profile

Validations:

Check required fields

Update changes to DB

5. AddServiceFrame

Purpose: Let users add skills/services they offer.

Inputs:

Service / Skill Name

Description

Proficiency Level (Beginner / Intermediate / Expert)

Buttons:

Save / Add Service

Validations:

Fields not empty

Save to services table in DB

6. ViewServiceFrame

Purpose: View all services offered by the logged-in user or all users.

Features:

JTable displaying:

Service Name

Description

Proficiency

Owner (User name)

Buttons:

Edit Service

Delete Service

Optional Features:

Search / Filter by skill

Sort by proficiency

7. FeedbackFrame

Purpose: View feedback given to logged-in user.

Features:

JTable showing:

From User

Rating (stars)

Comments

Buttons:

Give Feedback → opens GiveFeedbackFrame

Close

Optional Features:

Sort feedback by rating

8. GiveFeedbackFrame (optional)

Purpose: Allow users to give feedback to service providers.

Inputs:

To User (select from dropdown of users who provided services)

Rating (1–5 stars)

Comments

Buttons:

Submit Feedback

Validation:

All fields required

9. RequestsFrame (optional for major project enhancement)

Purpose: Users can request a service from another user.

Inputs:

Service (dropdown or search)

Message / Details

Buttons:

Send Request

Display:

Status of requests: pending / accepted / rejected

Database Tables & Relationships

users → stores user info

services → stores services offered (linked to users)

requests → stores service requests (linked to users and services)
feedback → stores feedback (linked to users)



CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100)
);



CREATE TABLE services (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    skill_name VARCHAR(100),
    description TEXT,
    proficiency VARCHAR(50),
    FOREIGN KEY (user_id) REFERENCES users(id)
);



CREATE TABLE requests (
    id INT AUTO_INCREMENT PRIMARY KEY,
    requester_id INT,
    service_id INT,
    message TEXT,
    status VARCHAR(50) DEFAULT 'Pending',
    FOREIGN KEY (requester_id) REFERENCES users(id),
    FOREIGN KEY (service_id) REFERENCES services(id)
);


CREATE TABLE feedback (
    id INT AUTO_INCREMENT PRIMARY KEY,
    from_user INT,
    to_user INT,
    rating INT,
    comments TEXT,
    FOREIGN KEY (from_user) REFERENCES users(id),
    FOREIGN KEY (to_user) REFERENCES users(id)
);
