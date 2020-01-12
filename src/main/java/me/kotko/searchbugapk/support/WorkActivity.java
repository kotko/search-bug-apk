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
        String Name = path.replace("/sources/", "");
        Name = Name.replace("/", ".");
        Name = Name.replace(".java", "");
        return Name;
    }
    public boolean CheckExported (){
        if(ActivityList.contains(path)){
            return true;
        }else{
            return false;
        }
    }
}
