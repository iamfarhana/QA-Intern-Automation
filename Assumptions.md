# Assumptions

## Environment Setup
- The application is available and accessible through a web browser.
- Automation is executed using Google Chrome browser.
- Selenium WebDriver with Java and TestNG is used for automation.
- The test environment has stable internet connectivity.

## JWT Behavior
- A JWT token is generated after successful login.
- The token is stored in browser local storage or session storage.
- The token is used to authenticate requests to protected pages.

## Token Expiration
- JWT tokens expire after a fixed duration.
- When the token expires, the user must log in again.
- Expired tokens should redirect users to the login page.

## Validation Rules
- Frontend UI performs basic validations (empty fields, format checks).
- Backend performs strict validation even if UI validation is bypassed.
- Email addresses must be unique in the system.
- Password must contain at least 12 characters including letters and numbers.