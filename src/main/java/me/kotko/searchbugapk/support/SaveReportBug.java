package me.kotko.searchbugapk.support;

import com.google.common.base.Strings;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class SaveReportBug {

    public SaveReportBug(String block, String CurrentActivity, String path, String id_app, String CurrentActivityName, String ParentActivity) throws IOException {
        saveHeaderLog(path, id_app);
        saveHeaderFile(path, id_app);

        saveBodyLog(block, CurrentActivity, path, CurrentActivityName, ParentActivity);
        saveBodyFile(block, CurrentActivity, path, CurrentActivityName, ParentActivity);

        saveFooterLog(path);
        saveFooterFile(path);

    }

    public void saveFooterFile(String path) throws IOException {
        writeFile(Strings.repeat("#", path.length()));
        writeFile("");
    }
    public void saveFooterLog(String path) throws IOException {
        System.out.println(Strings.repeat("#", path.length()));
        System.out.println();
    }
    public void saveBodyLog(String block, String CurrentActivity, String path, String CurrentActivityName, String ParentActivity){
        System.out.println(block);
        if(!ParentActivity.isEmpty()){
            System.out.println("Found potential vulnalabrity (Activity exported) >> Parent  "+ParentActivity);
        }else{
            System.out.println("Found potential vulnalabrity (Activity exported) >> "+CurrentActivityName);
        }

    }
    public void saveBodyFile(String block, String CurrentActivity, String path, String CurrentActivityName, String ParentActivity) throws IOException {
        writeFile(block);
        if(!ParentActivity.isEmpty()){
            writeFile("Found potential vulnalabrity (Activity exported) >> Parent  "+ParentActivity);
        }else{
            writeFile("Found potential vulnalabrity (Activity exported) >> "+ CurrentActivityName);
        }

    }

    public void saveHeaderLog(String path, String id_app){
        System.out.println("APP ID: " + id_app);
        System.out.println(path);
        System.out.println(Strings.repeat("=", path.length()));
    }
    public void saveHeaderFile(String path, String id_app) throws IOException {
        writeFile("APP ID: " + id_app);
        writeFile(path);
        writeFile(Strings.repeat("=", path.length()));
    }
    public void writeFile(String text) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/resources/results/report.html", true));
        writer.append(text+"\n");
        writer.close();
    }
}
