# Task 3 — WEB UI Forms (React 19, TypeScript, Ant Design)

> **Project:** Kaiburr Task Manager — Frontend (Task 3)

---

## 📌 Purpose

This repository contains the **Web UI frontend** for the Task Management application (Task 1). The UI allows creating, listing, searching, deleting tasks, running task commands and viewing command output.

The README below explains how to run, build and capture required screenshots for submission.

---

## 🧰 Technology stack

* React 19 + TypeScript
* Ant Design (UI components)
* Vite (recommended) or Create React App
* Axios / fetch for API calls
* Optional: Docker for container builds

---

## 📁 Repository structure (recommended)

```
kaiburr/
├─ public/
├─ src/
│  ├─ components/
│  │  ├─ TaskForm.tsx
│  │  ├─ TaskTable.tsx
│  │  ├─ RunTaskModal.tsx
│  │  └─ ...
│  ├─ pages/
│  ├─ services/
│  │  └─ api.ts
│  ├─ types/
│  ├─ App.tsx
│  └─ main.tsx
├─ screenshots/      
├─ package.json
└─ README.md           
```

---

## 🔧 Prerequisites

* Node.js (v18+) and npm or yarn
* Backend API (Task 1) running locally or accessible (default URL `http://localhost:8080`)

---

## ⚙️ Setup & Run (Development)

1. Clone the repo:

```bash
git clone https://github.com/Vijay14296/Task_3_kaiburr.git

```

2. Install dependencies:

```bash
npm install
# or
yarn
```

3. Configure API base URL (if needed):

* Create `.env` in project root or edit `src/services/api.ts`.

```
VITE_API_BASE_URL=http://localhost:8080
```

4. Start development server:

```bash
npm run dev
# or
yarn dev
```

Open [http://localhost:5173](http://localhost:5173) (or the printed URL)

---

## 🏗️ Build for production

```bash
npm run build
# or
yarn build
```

To preview the build locally:

```bash
npm run preview
# or
yarn preview
```



## 🧭 How to use the UI (features to demonstrate)

1. **Create Task**

   * Fill `Task Name`, `Owner`, `Command` and click **Save Task**.
2. **Show / List Tasks**

   * Tasks appear in the table below the form.
3. **Search Tasks**

   * Use the search input and click the magnifier icon to filter by name.
4. **Delete Task**

   * Click **Delete** on a row to remove a task (confirm if required).
5. **Run Task**

   * Click **Run** to trigger the backend `PUT /tasks/{id}/run`.
6. **View Output**

   * Click the modal/view button to open the task execution output. Modal shows `startTime`, `endTime`, and `output`.

---

## ✅ Accessibility & Usability Notes (what was implemented)

* Semantic form labels and placeholders for inputs (screen-reader friendly).
* Buttons and inputs have descriptive `aria-label` attributes where needed.
* Keyboard accessible actions (tab order, enter to submit where applicable).
* Clear visual focus outlines for inputs and buttons.
* Color contrast is kept reasonable for text and buttons.

Include any additional accessibility checks you performed (e.g., Lighthouse, Axe).

---

## 🖼️ Screenshots


1. **Create Task (Form)**

```
![Create Task](./screenshots/create_task.png)
```

2. **Task List / Table (after creating tasks)**

```
![Task List](./screenshots/task_list.png)
```

3. **Search Result**

```
![Search Task](./screenshots/search_task.png)
```

4. **Run Task (API trigger / in-progress)**

```
![Run Task](./screenshots/run_task.png)
```



5. **Delete Task confirmation or after delete**

```
![Delete Task](./screenshots/delete_task.png)
```


---


---




---


---

## 📅 Author / Submission

* **Name:** A S Vijay
* **Task:** Task 3 — Web UI Forms
* **Date:** 20 October 2025
* **GitHub repo:** `https://github.com/Vijay14296/Task_3_kaiburr.git`

---







---

## 📚 References

* Ant Design documentation: [https://ant.design/docs/react/introduce](https://ant.design/docs/react/introduce)
* React 19 docs: [https://react.dev](https://react.dev)
* Vite: [https://vitejs.dev](https://vitejs.dev)

---

