# 📱 Assignment 3 — OTP Login Validation App

## 🧩 Overview
This Android app demonstrates a **Login Validation System** with basic email, password, and OTP verification.  
It ensures user input correctness using **real-time validation**, and limits OTP attempts for added security.

---

## 🚀 Features
✅ Email validation using Android’s built-in `Patterns.EMAIL_ADDRESS`  
✅ Password and OTP field validation with dynamic button enabling  
✅ OTP verification logic (with a hardcoded OTP for demo purposes)  
✅ Lockout mechanism after **3 wrong OTP attempts**  
✅ Real-time UI feedback using `TextWatcher`

---

## 🏗️ Project Structure
```plaintext
Assignment3/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/shobhu/assignment3/
│   │   │   │   └── MainActivity.kt
│   │   │   ├── res/
│   │   │   │   └── layout/
│   │   │   │       └── activity_main.xml
│   │   │   └── AndroidManifest.xml
```

---

## 🧠 How It Works

### 1️⃣ Input Fields
- **Email:** Must be valid format (checked using `Patterns.EMAIL_ADDRESS`)
- **Password:** Must not be empty
- **OTP:** 4-digit numeric field

### 2️⃣ Login Button
- Disabled until all fields are valid
- Enabled automatically when inputs are correct

### 3️⃣ OTP Verification
- Correct OTP = ✅ “Login Successful 🎉”  
- Wrong OTP = ⚠️ Toast warning  
- 3 wrong attempts = ❌ Lock login button and show warning  

---

## 🧩 Core Logic (MainActivity.kt)
```kotlin
private val correctOtp = "1234"
private var wrongOtpCount = 0
```

- Keeps track of wrong OTP attempts  
- Validates email, password, and OTP dynamically  
- Locks user after 3 wrong OTP entries  

---

## 🖼️ UI Layout (activity_main.xml)
- Built with **LinearLayout**  
- Contains:
  - `EditText` for Email, Password, and OTP  
  - `Button` for Login  
  - `TextView` for displaying lockout warnings  

---

## 🧪 Example Flow
1. User enters email → password → OTP  
2. If OTP = `1234` → Success message 🎉  
3. Else → "Wrong OTP. Try again."  
4. After 3 wrong OTPs → Button disabled + red warning message  

---

## ⚙️ Tech Stack
- **Language:** Kotlin  
- **Framework:** Android SDK  
- **UI Layout:** XML (LinearLayout)  
- **IDE:** Android Studio  

---

## 📸 Output (Expected)
| State | Description |
|-------|--------------|
| 🔹 Initial | Login button disabled until inputs valid |
| 🔹 Valid Inputs | Login enabled |
| 🔹 Wrong OTP | Toast “Wrong OTP. Try again.” |
| 🔹 After 3 wrong attempts | “❌ Wrong OTP entered 3 times!” and login disabled |

---

## 🧱 Future Improvements
- Integrate real OTP verification via Email/SMS  
- Add password encryption  
- Implement Forgot Password & Resend OTP features  
- Improve UI using ConstraintLayout or Material Components  

---

## 👨‍💻 Author
**ShobhU**  
🎓 College Student | 💡 Passionate about Android Development & Problem Solving  
