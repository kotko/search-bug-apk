package me.kotko.searchbugapk.support;

import com.google.common.base.Strings;

import java.io.*;
import java.util.ArrayList;

public class SaveReportBug {


//    <div class="card">
//  <div class="card-header">
//    Quote
//            </div>
//  <div class="card-body">
//    <blockquote class="blockquote mb-0">
//    <p>Lorem ipsum dolor sit amet, consectetur adipiscing elit. Integer posuere erat a ante.</p>
//      <footer class="blockquote-footer">Someone famous in <cite title="Source Title">Source Title</cite></footer>
//    </blockquote>
//  </div>
//</div>


    static String FileReport = "/Users/"+SearchBug.USERNAME+"/Documents/hackerone/Android/search-bug-apk/src/main/resources/results/report.html";

    public SaveReportBug(String hidden_block, String block, String CurrentActivity, String path, String id_app, String CurrentActivityName, String ParentActivity) throws IOException {
        saveHeaderLog(path, id_app);
        saveHeaderFile(path, id_app);

        saveBodyLog(hidden_block, block, CurrentActivity, path, CurrentActivityName, ParentActivity);
        saveBodyFile(hidden_block, block, CurrentActivity, path, CurrentActivityName, ParentActivity);

        saveFooterLog(path);
        saveFooterFile(path);

    }

    public void saveFooterFile(String path) throws IOException {
//        writeFile("<p>"+Strings.repeat("#", path.length())+"</p>");
//        writeFile("<br>");
        writeFile("</div><br>");
    }
    public void saveFooterLog(String path) throws IOException {
        System.out.println(Strings.repeat("#", path.length()));
        System.out.println();
    }
    public void saveBodyLog(String hidden_block, String block, String CurrentActivity, String path, String CurrentActivityName, String ParentActivity){
        System.out.println(block);
        if(!ParentActivity.isEmpty()){
            System.out.println("Found potential vulnalabrity (Activity exported) >> Parent  "+ParentActivity);
        }else{
            System.out.println("Found potential vulnalabrity (Activity exported) >> "+CurrentActivityName);
        }

    }
    public void saveBodyFile(String hidden_block, String block, String CurrentActivity, String path, String CurrentActivityName, String ParentActivity) throws IOException {
        writeFile("<div class=\"card-body\"><p>"+block+"</p>");
        writeFile("<div style=\"display:none\">"+hidden_block+"</div>");
        if(!ParentActivity.isEmpty()){
//            writeFile("<p class=\"text-info\"><b>Parent Activity name</b> >> "+ParentActivity+"</p>");
            writeFile("<p class=\"text-info\"><b>Parent Activity name</b> >> <span style=\"user-select: all;\">"+ ParentActivity+"</span></p>");
        }else{
            writeFile("<p class=\"text-info\"><b>Activity name</b> >> <span style=\"user-select: all;\">"+ CurrentActivityName+"</span></p>");
        }
        writeFile("</div>");

    }

    public void saveHeaderLog(String path, String id_app){
        System.out.println("APP ID: " + id_app);
//        System.out.println(path);
        System.out.println(Strings.repeat("=", path.length()));
    }
    public void saveHeaderFile(String path, String id_app) throws IOException {
        writeFile("<div class=\"card\">");
        writeFile("<div class=\"card-header\"><strong>APP ID: </strong><span style=\"user-select: all;\">" + id_app+"</span>   <a target=\"_blank\"  href=\"https://play.google.com/store/apps/details?id="+id_app+"\"><em class=\"badge badge-info\">Google Play</em></a> <input type=\"checkbox\"></div>");
//        writeFile(path);
//        writeFile("<p>"+Strings.repeat("=", path.length())+"</p>");
    }
    public static void cleanFile() throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FileReport, false));
        writer.append("");
        writer.close();
    }
    public static void writeFile(String text) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FileReport, true));
        writer.append(text+"\n");
        writer.close();
    }
    public static void start() throws IOException {
        writeFile("<html><head><title>REPORT bugs</title><link rel=\"stylesheet\" href=\"https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css\" integrity=\"sha384-Vkoo8x4CGsO3+Hhxv8T/Q5PaXtkKtu6ug5TOeNV6gBiFeWPGFN9MuhOf23Q9Ifjh\" crossorigin=\"anonymous\"><body>");
    }
    public static void finish() throws IOException {
        writeFile("</body></html>");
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

        if (fileContents.contains("<div style=\"display:none\">"+text+"</div>") || fileContents.contains(text) ) {
            return true;
        }else{
            return false;
        }
    }
}
