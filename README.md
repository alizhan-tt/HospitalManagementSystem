# HospitalManagementSystem — Test Results

| Test scenario | Input | Expected result | Actual result |
| :--- | :--- | :--- | :--- |
| Create patient and doctor objects | 3 Patients, 3 Doctors (no-arg & parameterized) | Unique IDs across both subclasses | Pass — IDs 1..6 assigned uniquely |
| Invalid name, age or salary | `new Person("   ", -5)`, `setSalary(-100)` | Safe constructor default or unchanged existing value | Pass — `"Unknown"`, `0`, salary preserved |
| Charge 2000 to balance 5000 | Option `6`, patient ID `1`, amount `2000` | Balance becomes 7000 | Pass — balance updated to `7000.0` |
| Pay 3000 from balance 7000 | Option `7`, patient ID `1`, amount `3000` | Balance becomes 4000 | Pass — balance updated to `4000.0` |
| Pay 5000 from balance 4000 | Option `7`, patient ID `1`, amount `5000` | Rejected; balance unchanged | Pass — error shown, balance remains `4000.0` |
| Zero, negative or nonfinite amount | `0`, `-50`, `Double.POSITIVE_INFINITY` | Rejected; balance unchanged | Pass — rejected, balance unchanged |
| Update a doctor specialization | Option `8`, doctor ID `4`, `"Neuro-Oncology"` | Appointment displays updated value | Pass — linked appointment shows updated specialization |
| Display department / appointment | Options `3` and `4` | Correct linked objects and owned details | Pass — aggregated doctors & composed details shown |
| Unknown ID or invalid menu input | `"abc"`, ID `999` | Error message; menu continues | Pass — warning printed, loop continues |
| Select Exit | Option `0` | Application terminates normally | Pass — exit message printed, process ends (0) |