# OtpAuthApp
This Android application demonstrates a passwordless login flow using Email and OTP, built completely using Kotlin and Jetpack Compose.
# Passwordless Authentication App (Email + OTP)

This Android application implements a passwordless authentication system using Email and OTP.
The complete logic is implemented locally without using any backend services.

The project demonstrates understanding of modern Android development using Kotlin, Jetpack Compose,
ViewModel architecture, and proper state management.

---

## Application Execution Flow

### 1. App Launch
- The application starts from MainActivity.
- AuthViewModel is initialized using ViewModelProvider.
- UI is rendered using Jetpack Compose.

---

### 2. Login Screen
- User is shown an email input field.
- User enters an email address.
- On clicking "Send OTP", OTP generation process starts.
- Email value is stored in AuthState.

---

### 3. OTP Generation Logic
- OTP is generated locally using OtpManager.
- A random 6-digit OTP is created.
- OTP data is stored per email using a Map data structure.

Each OTP contains:
- OTP value
- Timestamp of generation
- Remaining attempts (default: 3)

When a new OTP is generated:
- Previous OTP for that email is invalidated.
- Attempt count is reset.

Logged Event:
- OTP generated

---

### 4. OTP Validation Logic
When user enters OTP:
- Validation is performed using OtpManager.validateOtp().

Validation rules:
- OTP length: 6 digits
- OTP expiry: 60 seconds
- Maximum attempts allowed: 3

Validation flow:
- If OTP is expired → validation fails.
- If attempts exceed limit → validation fails.
- If OTP matches → login successful.
- Otherwise → attempts are reduced.

Logged Events:
- OTP validation success
- OTP validation failure

---

### 5. Session Screen
After successful OTP verification:
- User is navigated to the session screen.
- Session start time is recorded.
- Live session duration is displayed in mm:ss format.
- Timer updates every second using coroutine and LaunchedEffect.

The session timer:
- Survives recompositions
- Stops correctly on logout

---

### 6. Logout
- User clicks the Logout button.
- OTP data for the email is cleared.
- Session state is reset.
- User is redirected back to Login screen.

Logged Event:
- Logout

---

## Architecture Used

- ViewModel is used for business logic.
- UI State is represented using AuthState.
- One-way data flow is maintained between UI and ViewModel.
- No UI logic is placed inside ViewModel.

---

## Data Structures Used

Map<String, OtpData>

Reason:
- Stores OTP data separately for each email
- Allows easy OTP invalidation
- Efficient lookup and update

---

## Time-Based Logic

- OTP expiry is handled using timestamp comparison.
- Session duration is calculated using current system time.
- Coroutines are used for continuous timer updates.

---

## External SDK Integration

### Timber Logging
Timber is used for logging important application events.

Logged events:
- OTP generated
- OTP validation success
- OTP validation failure
- Logout

Timber was chosen because it is lightweight and suitable for debugging and event tracking.

---

## Tech Stack

- Language: Kotlin
- UI: Jetpack Compose
- Architecture: ViewModel + UI State
- Asynchronous handling: Coroutines
- Logging SDK: Timber

---

## AI Usage Disclosure

GPT was used for understanding Jetpack Compose concepts and architecture guidance.
All core logic, OTP implementation, and execution flow were written and understood by me.

---

## Notes

- No backend or API integration is used.
- Entire authentication flow is implemented locally.
- Focus of the project is on logic, architecture, and understanding of concepts.
