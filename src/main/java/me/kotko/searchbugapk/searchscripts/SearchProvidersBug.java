package me.kotko.searchbugapk.searchscripts;

import me.kotko.searchbugapk.support.SaveProvidersBug;
import me.kotko.searchbugapk.support.SaveReportBug;
import me.kotko.searchbugapk.support.WorkActivity;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class SearchProvidersBug {
    public SearchProvidersBug(File projectDir, String id_app, ArrayList ActivityList) {

//        String textCheck =

        String text = "";

        String text1 = text.join("\n", ActivityList);
//        System.out.println(text1);
        WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, "");
        if (!SaveProvidersBug.existInFile(text1)) {
            try {
                new SaveProvidersBug(text1, "", "path", id_app, "", "");
            } catch (IOException e) {
//                e.printStackTrace();
            }
        }
    }
}
