# SmartQuiz - Java EE Servlet Backend

SmartQuiz ၏ Java Enterprise Edition (Jakarta Servlets) Backend API Service ဖြစ်ပါသည်။ MySQL Database, Servlet Controllers, DAOs နှင့် CORS REST API endpoints များ ပါဝင်ပါသည်။

---

## 🛠️ Prerequisites (လိုအပ်ချက်များ)

- **Java JDK:** Version 21 (သို့မဟုတ် Java 17+)
- **Application Server:** Apache Tomcat 10.x / 11.x
- **Database:** MySQL Server 8.0+ / XAMPP MySQL
- **Build Tool / IDE:** Eclipse Enterprise Java IDE / IntelliJ IDEA / VS Code

---

## 🚀 Setup & Execution Guide (စတင်အသုံးပြုပုံ)

### 1. Database Setup (MySQL)
1. MySQL Server (သို့မဟုတ် XAMPP MySQL) ကို စတင် (Start) ပါ။
2. Project root တွင်ရှိသော **[smartquizdb.sql](smartquizdb.sql)** ကို phpMyAdmin သို့မဟုတ် Command Line မှတစ်ဆင့် Import ပြုလုပ်ပါ-
   ```bash
   mysql -u root -p < smartquizdb.sql
   ```
3. Database `smartquizdb` အောင်မြင်စွာ ဖန်တီးပြီး Table များ ပေါ်လာပါမည်။

### 2. Database Connection Configuration
- မူလ Password ကို **`811983`** ဟု သတ်မှတ်ထားပြီး Password မပါရှိပါကလည်း အလိုအလျောက် Fallback ပြုလုပ်ပေးပါသည်။
- အကယ်၍ မိမိ MySQL Password အသစ် ပြောင်းလိုပါက `src/main/resources/db.properties.example` ကို `src/main/resources/db.properties` ဟု အမည်ပြောင်း၍ ပြင်ဆင်နိုင်ပါသည်:
   ```properties
   db.url=jdbc:mysql://localhost:3306/smartquizdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&useUnicode=true&characterEncoding=UTF-8
   db.user=root
   db.password=YOUR_MYSQL_PASSWORD
   ```

### 3. Run on Apache Tomcat
1. Project ကို Eclipse သို့မဟုတ် IntelliJ တွင် Import (`Existing Project`) လုပ်ပါ။
2. Apache Tomcat Server တွင် Deploy လုပ်၍ Run ပါ (`http://localhost:8080/SmartQuizJavaEE`)။
3. REST API Endpoint စစ်ဆေးရန်:
   - `http://localhost:8080/SmartQuizJavaEE/DashboardDataController?format=json`

---

## 🔑 Demo Account Logins (အကောင့်များ)

| Role | Email / Roll No | Password | Notes |
|---|---|---|---|
| **Admin** | `admin@smartquiz.com` | `admin123` | Full system administrator |
| **Teacher** | `teacher@smartquiz.com` | `teacher123` | IST Department Instructor |
| **Teacher** | `teacher2@smartquiz.com` | `teacher123` | CE Department Instructor |
| **Student** | `john@mail.com` (`3IST-101`) | `std123` | Approved Student |
| **Student** | `alice@mail.com` (`3CE-102`) | `std123` | Approved Student |
