## React RUM App (local SDK)

Prereqs: backend running on http://localhost:8080 and local SDK built.

1) Build local SDK once
```bash
cd ..\rum-sdk
npm install
npm run build
```

2) Install and run the React app
```bash
cd ..\react-rum-app
npm install
npm run dev
```

3) Open the app
- Visit http://localhost:5173
- Click buttons to send Log/Metric/Event

4) Verify in backend
- H2 console: http://localhost:8080/h2-console (JDBC: `jdbc:h2:mem:rumdb`)
- Check tables: `RUM_LOGS`, `RUM_METRICS`, `RUM_EVENTS`


