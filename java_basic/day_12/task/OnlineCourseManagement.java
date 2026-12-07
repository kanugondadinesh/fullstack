class Course {

    int courseId;

    String courseName;

    double courseFee;

    Course(int id, String name, double fee) {

        courseId = id;

        courseName = name;

        courseFee = fee;

    }

}

class OnlineCourse extends Course {

    String platformName;

    String duration;

    OnlineCourse(int id, String name, double fee, String platform, String dur) {

        super(id, name, fee);

        platformName = platform;

        duration = dur;

    }

    double calculateFinalFee() {

        return courseFee - (courseFee * 0.10);

    }

    void displayDetails() {

        System.out.println("Online Course -> ID: " + courseId + " Name: " + courseName + " Platform: " + platformName + " Duration: " + duration + " Base Fee: " + courseFee + " Final Fee: " + calculateFinalFee());

    }

}

class OfflineCourse extends Course {

    String classroomLocation;

    String batchTiming;

    OfflineCourse(int id, String name, double fee, String location, String timing) {

        super(id, name, fee);

        classroomLocation = location;

        batchTiming = timing;

    }

    double calculateFinalFee() {

        return courseFee + 1000;

    }

    void displayDetails() {

        System.out.println("Offline Course -> ID: " + courseId + " Name: " + courseName + " Location: " + classroomLocation + " Timing: " + batchTiming + " Base Fee: " + courseFee + " Final Fee: " + calculateFinalFee());

    }

}

public class OnlineCourseManagement {

    public static void main(String[] args) {

        OnlineCourse oc = new OnlineCourse(101, "Java Full Stack", 10000, "Udemy", "3 Months");

        OfflineCourse ofc = new OfflineCourse(102, "Python AI", 12000, "Room 204", "10:00 AM - 12:00 PM");

        oc.displayDetails();

        ofc.displayDetails();

    }

}

