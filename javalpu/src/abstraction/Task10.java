package abstraction;

public class Task10 {
	public static void main(String[] args) {

        Course online = new OnlineCourse(60, 3);
        Course offline = new OfflineCourse(24, 3);

        online.startCourse();
        System.out.println( online.calculateDuration());
        online.endCourse();

        offline.startCourse();
        System.out.println(offline.calculateDuration());
        offline.endCourse();
    }

}

abstract class Course {

    void startCourse() {
        System.out.println("Course started");
    }

    void endCourse() {
        System.out.println("Course ended");
    }

    abstract int calculateDuration(); 
}

class OnlineCourse extends Course {

    private int totalVideos;
    private int videosPerDay;

    OnlineCourse(int totalVideos, int videosPerDay) {
        this.totalVideos = totalVideos;
        this.videosPerDay = videosPerDay;
    }


    int calculateDuration() {
        return totalVideos / videosPerDay;
    }
}

class OfflineCourse extends Course {

    private int totalClasses;
    private int classesPerWeek;

    OfflineCourse(int totalClasses, int classesPerWeek) {
        this.totalClasses = totalClasses;
        this.classesPerWeek = classesPerWeek;
    }

    
    int calculateDuration() {
        return totalClasses / classesPerWeek;
    }
}



