package me.kotko.support;

import java.util.ArrayList;

public class WorkActivity {

    ArrayList ActivityList;
    String path;
    public WorkActivity(ArrayList ActivityList, String path) {
        this.ActivityList = ActivityList;
        this.path = path;
    }

    public boolean Check (){
        if(ActivityList.contains(path)){
            return true;
        }else{
            return false;
        }
    }
}
