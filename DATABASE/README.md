# DATABASE

File storage for the Java backend. When the server runs it creates and updates:

- `users.txt`  registered users (passwords stored as SHA-256 hashes)
- `logs.txt`   symptom, weight, blood pressure, water and kick logs
- `appts.txt`  appointments

Plain tab-separated text, as stated in the project limitations (no cloud database).
The standalone tracker (`frontend/G-SPOT-tracker.html`) keeps its own data in the browser's `localStorage`.
