package box;

import points.*;

public class PointStart {
    public static void pointStarter(Box<? super Dot3> box, Dot3 dot){
        box.setValue(dot);
    }

    @Override
    public String toString() {
        return "PointStart{}";
    }
}
