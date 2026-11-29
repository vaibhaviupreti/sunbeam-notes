**Instruction Guide: Express.js Backend Implementation**

Follow these steps in sequence to implement a RESTful backend for an online food ordering system:

---

**1. Initial Setup**

- Create the project folder and initialize Node.js project.
- Install required packages: `express`, `mysql2`, `cors`, `multer`, `bcrypt`, and optionally `nodemon` for development.
- Organize your folders and create key files (such as `server.js`, utility modules) for clean structure.

---

**2. Utility Functions**

- Implement common utility functions (e.g., response formatting, config settings).
- Include a separate module for error handling middleware for consistent error responses.

---

**3. Routers Setup**

- Create router files for different entities (users, foods).
- Set up route structure in the main server file.

---

**4. User Routes**

- Implement all major user operations:
  - **Registration**: Validate input, hash passwords using bcrypt, check for duplicate emails.
  - **Login**: Simple authentication logic (JWT not implemented yet).
  - **CRUD Operations**: Retrieve users by ID/email, update profiles, change password, delete user.
  - **NOTE**: You need to modify existing user passwords in database as they were not encrypted. You can use "Change Password" PATCH request from Postman for the same.

---

**5. Food Routes**

- Implement all major food item operations:
  - **CRUD Operations**: Get all foods, get by ID, add, update, delete food items.
  - **Image Handling**: Use multer to enable image upload for food items.
  - **NOTE:** No Endpoints to retrieve uploaded images. Images served from 'static' folder.

---

**7: Order Routes Implementation**

- Create order-related routes and logic:
  - Allow users to place orders for food items.
  - Implement endpoints for viewing, placing and updating orders.

---

**8. Testing**

- Test endpoints using Postman with bundled API requests for various scenarios (success, error, edge cases).

---

**Pending Implementation**

- **JWT Authentication**: Not implemented yet, ensure to add token-based authentication to protect endpoints later.

---

Follow each step, write code matching the commit sequence, and test as you go.  
Use middleware, validation, and modular code organization for best results.  
Refer to sample commits for actual logic and structure.
