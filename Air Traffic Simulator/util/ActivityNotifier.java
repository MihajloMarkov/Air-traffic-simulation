package util;

public class ActivityNotifier {
    private static Runnable activityCallback;
    
    public static void setActivityCallback(Runnable callback) {
        activityCallback = callback;
    }
    
    public static void notifyActivity() {
        if (activityCallback != null) {
            activityCallback.run();
        }
    }
}