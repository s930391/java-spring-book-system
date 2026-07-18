# ESUN Book Borrowing System

本專案為 Java Spring Boot 實作練習，基於原本的選課系統架構進行調整，改為簡易書籍借閱系統。

系統提供使用者登入、書籍清單查詢、勾選借閱書籍，以及顯示已借閱書籍等功能。

## 使用技術

- Java
- Spring Boot
- Spring MVC
- Spring JDBC
- Thymeleaf
- H2 Database
- Maven
- Lombok

## 專案功能

### 1. 使用者登入

使用者可透過帳號與密碼登入系統。

測試帳號：

| 帳號 | 密碼 |
|---|---|
| aaa | 123 |
| bbb | 123 |

### 2. 書籍清單

登入成功後，系統會顯示所有可借閱書籍。

書籍資料包含：

- 書籍代碼
- 書名
- 作者
- 出版社

### 3. 借閱書籍

使用者可勾選想借閱的書籍，送出後系統會將借閱紀錄存入資料庫。

### 4. 借閱結果

借閱成功後，系統會顯示該使用者已借閱的書籍清單。

## 專案結構

```text
src/main/java
├── com.example.demo
│   ├── DemoApplication.java
│   ├── controller
│   │   └── ServletController.java
│   ├── bo
│   │   ├── CourseBo.java
│   │   ├── StudentBo.java
│   │   └── TakenBo.java
│   └── dao
│       ├── CourseRepository.java
│       ├── JdbcCourseRepository.java
│       ├── StudentRepository.java
│       ├── JdbcStudentRepository.java
│       ├── TakenRepository.java
│       └── JdbcTakenRepository.java
└── data
    ├── Course.java
    ├── Student.java
    └── Taken.java
```

```text
src/main/resources
├── application.properties
├── schema.sql
├── data.sql
└── templates
    ├── login.html
    ├── course.html
    └── success.html
```

## 架構說明

本專案沿用原本選課系統的命名架構，並將功能語意調整為書籍借閱：

| 原本名稱 | 本專案代表意義 |
|---|---|
| Student | 使用者 |
| Course | 書籍 |
| Taken | 借閱紀錄 |

## 頁面路由

| 路徑 | 說明 |
|---|---|
| `/` | 登入頁面 |
| `/login` | 處理登入 |
| `/course` | 顯示書籍清單 |
| `/taken` | 顯示已借閱書籍 |

## 資料庫設計

### Student

儲存使用者登入資料。

| 欄位 | 說明 |
|---|---|
| sid | 使用者帳號 |
| password | 密碼 |

### Course

儲存書籍資料。

| 欄位 | 說明 |
|---|---|
| cid | 書籍代碼 |
| name | 書名 |
| author | 作者 |
| publisher | 出版社 |

### Taken

儲存使用者借閱紀錄。

| 欄位 | 說明 |
|---|---|
| sid | 使用者帳號 |
| cid | 書籍代碼 |

## 執行方式

使用 Maven 啟動專案：

```bash
./mvnw spring-boot:run
```

或在 Windows 執行：

```bash
mvnw.cmd spring-boot:run
```

啟動後開啟瀏覽器：

```text
http://localhost:8080
```

## 測試流程

1. 開啟 `http://localhost:8080`
2. 使用帳號 `aaa`，密碼 `123` 登入
3. 進入書籍清單頁面
4. 勾選欲借閱的書籍
5. 點擊送出
6. 系統顯示已借閱書籍清單

## 備註

本專案為實作題展示用途，主要目標為完成基本登入、書籍清單與借閱流程，因此未加入完整會員註冊、權限控管、借閱數量限制與還書功能。
