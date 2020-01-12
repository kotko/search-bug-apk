package me.kotko.searchbugapk.support;

import java.io.File;
import java.util.ArrayList;

public class WorkActivity {

    ArrayList ActivityList;
    String path;
    File projectDir;
    public WorkActivity(File projectDir, ArrayList ActivityList, String path) {
        this.ActivityList = ActivityList;
        this.path = path;
        this.projectDir = projectDir;
    }
    public String GetCurrentActivity(){
        String curfile = (String) this.path;
        return curfile;
    }
    public String GetCurrentActivityName(){
        String curfile = (String) this.path;
        curfile = projectDir + curfile;

        String[] bitssss = curfile.split("/");
        String handleActivityName = bitssss[bitssss.length - 1];
        String handleActivityNamef = handleActivityName.replace(".java", "");
        final String currentacti = handleActivityNamef;
        return currentacti;
    }
    public boolean CheckExported (){
        if(ActivityList.contains(path)){
            return true;
        }else{
            return false;
        }
    }
}
