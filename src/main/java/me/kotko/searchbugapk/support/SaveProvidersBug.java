package me.kotko.searchbugapk.support;

import com.google.common.base.Strings;

import java.io.*;
import java.util.ArrayList;

public class SaveProvidersBug {
    static String FileReport = "/Users/"+SearchBug.USERNAME+"/Documents/hackerone/Android/search-bug-apk/src/main/resources/results/report.html";

    public SaveProvidersBug(String hidden_block, String block, String CurrentActivity, String path, String id_app, String CurrentActivityName, String ParentActivity) throws IOException {
        saveHeaderLog(path, id_app);
        saveHeaderFile(path, id_app);

        saveBodyLog(hidden_block, block, CurrentActivity, path, CurrentActivityName, ParentActivity);
        saveBodyFile(hidden_block, block, CurrentActivity, path, CurrentActivityName, ParentActivity);

        saveFooterLog(path);
        saveFooterFile(path);

    }

    public void saveFooterFile(String path) throws IOException {
        writeFile("</div><br>");
    }
    public void saveFooterLog(String path) throws IOException {
        System.out.println(Strings.repeat("#", path.length()));
        System.out.println();
    }
    public void saveBodyLog(String hidden_block, String block, String CurrentActivity, String path, String CurrentActivityName, String ParentActivity){
        System.out.println(block);
        if(!ParentActivity.isEmpty()){
//            System.out.println("Found potential vulnalabrity (Activity exported) >> Parent  "+ParentActivity);
        }else{
//            System.out.println("Found potential vulnalabrity (Activity exported) >> "+CurrentActivityName);
        }

    }
    public void saveBodyFile(String hidden_block, String block, String CurrentActivity, String path, String CurrentActivityName, String ParentActivity) throws IOException {
        writeFile("<div class=\"card-body\"><p>"+block+"</p>");
        writeFile("<div style=\"display:none\">"+hidden_block+"</div>");

        writeFile("</div>");

    }

    public void saveHeaderLog(String path, String id_app){
        System.out.println("APP ID: " + id_app);
//        System.out.println(path);
        System.out.println(Strings.repeat("=", path.length()));
    }
    public void saveHeaderFile(String path, String id_app) throws IOException {
        writeFile("<div class=\"card\">");
        writeFile("<div class=\"card-header\"><strong>APP ID: </strong><span style=\"user-select: all;\">" + id_app+"</span>   <a target=\"_blank\"  href=\"https://play.google.com/store/apps/details?id="+id_app+"\"><em class=\"badge badge-info\">Google Play</em></a>  <b>Providers</b></div>");
    }
    public static void cleanFile() throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FileReport, false));
        writer.append("");
        writer.close();
    }
    public void writeFile(String text) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FileReport, true));
        writer.append(text+"\n");
        writer.close();
    }
    public static Boolean existInFile(String text){
        final String files = FileReport;
        String line = null;
        ArrayList<String> fileContents = new ArrayList<>();
        try {
            FileReader fReader = new FileReader(files);
            BufferedReader fileBuff = new BufferedReader(fReader);
            while ((line = fileBuff.readLine()) != null) {
                fileContents.add(line);
            }
            fileBuff.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        if (fileContents.contains(text)) {
            return true;
        }else{
            return false;
        }
    }
}
