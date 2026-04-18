# 📚 KitaabGhar – A Digital Library App

## 👩‍💻 About the Project

KitaabGhar is a simple Android application built using **Kotlin** in **Android Studio**. The idea behind this project was to create a digital space where users can not only read books but also stay engaged while doing so.

Instead of giving direct access to all books, the app introduces a small twist — users need to **earn credits by attempting quizzes**, and those credits can then be used to unlock books. This makes the experience a little more interactive and meaningful rather than just scrolling and reading.

---

## ✨ What the App Offers

* 🔐 Login and Registration system
* 📚 Books organized by genres like Fiction, Fantasy, Classics, and Self Growth
* 🎯 Quiz section to earn credits
* 💰 Credit-based system to unlock books
* 📖 Detailed book view with content
* 💬 Quotes section for a light and motivational touch
* 🛠️ Admin panel to add new books
* 🎨 Clean and modern UI (Netflix-style scrolling)
* 💾 Works offline using Room Database

---

## 🧠 How the App Works

1. **User Login/Register**
   When the app starts, users can either register or log in. Their data is stored locally using Room Database.

2. **Home Screen**
   After logging in, users land on the main screen where books are displayed in different categories. The layout is designed to be simple and easy to explore.

3. **Quiz Section**
   Users can attempt quizzes to earn credits.

   * Correct answer → +1 credit
   * Wrong answer → −1 credit

4. **Reading Books**
   Each book requires a certain number of credits.
   When a user clicks a book:

   * If they have enough credits → book opens
   * If not → they are asked to earn more credits

5. **Admin Panel**
   The admin can add new books into the system, making the app flexible and easy to update.

---

## 🔄 Basic Flow of the App

```plaintext id="q7y2op"
Login/Register → Home Screen → Choose Action

If Quiz:
Quiz → Score → Credits Updated

If Book:
Click Book → Check Credits → Deduct → Open Book
```

---

## 🗄️ Database (Room)

This app uses **Room Database**, which stores all data locally on the device.

### What is stored?

* User details (username, password, credits)
* Book details (title, author, content, genre, credits required)

### How data moves:

```plaintext id="r3a1tw"
UI → Activity → DAO → Database  
Database → DAO → Activity → UI
```

This ensures smooth and fast performance even without internet.

---

## 🛠️ Technologies Used

* **Kotlin** (Programming Language)
* **Android Studio** (IDE)
* **Room Database** (Local Storage)
* **RecyclerView & CardView** (UI Design)
* **Material Design Components**

---

## 🚀 Future Scope

There are many ways this project can be improved in the future:

* Adding online database support (Firebase)
* Search and filter options
* User profiles and history
* Personalized book recommendations

---

## 📌 Final Thoughts

KitaabGhar is a small step towards making reading more interactive and enjoyable.
While building this project, I got hands-on experience with Android development, database handling, and UI design.

More importantly, it helped me understand how different parts of an app — UI, logic, and database — come together to create a complete working system.

---

## 🙌 Author

**Sara**
MCA Student

---

⭐ *Thank you for checking out this project!*
