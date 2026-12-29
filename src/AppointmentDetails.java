public class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = isNonBlank(date) ? date.trim() : "TBD";
        this.time = isNonBlank(time) ? time.trim() : "TBD";
        this.room = isNonBlank(room) ? room.trim() : "Unassigned";
    }

    private boolean isNonBlank(String value) {
        return value != null && !value.isBlank();
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "AppointmentDetails{date='" + date + "', time='" + time + "', room='" + room + "'}";
    }
}