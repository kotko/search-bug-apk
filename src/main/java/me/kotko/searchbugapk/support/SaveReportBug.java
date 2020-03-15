package me.kotko.searchbugapk.support;

import com.google.common.base.Strings;

import java.io.*;
import java.util.ArrayList;

public class SaveReportBug {


    public static String MD5(String md5) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
            byte[] array = md.digest(md5.getBytes());
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < array.length; ++i) {
                sb.append(Integer.toHexString((array[i] & 0xFF) | 0x100).substring(1,3));
            }
            return sb.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
        }
        return null;
    }


    static String FileReport = "/Users/"+SearchBug.USERNAME+"/Documents/hackerone/Android/search-bug-apk/src/main/resources/results/report.html";
    static String CheckFileReport = "/Users/"+SearchBug.USERNAME+"/Documents/hackerone/Android/search-bug-apk/src/main/resources/results/checkFile.txt";

    public SaveReportBug(String content, String hidden_block, String block, String CurrentActivity, String path, String id_app, String CurrentActivityName, String ParentActivity) throws IOException {
        saveToCheckFile(hidden_block);

        saveHeaderLog(path, id_app);
        saveHeaderFile(path, id_app);

        saveBodyLog(hidden_block, block, CurrentActivity, path, CurrentActivityName, ParentActivity);
        saveBodyFile(content, hidden_block, block, CurrentActivity, path, CurrentActivityName, ParentActivity);

        saveFooterLog(path);
        saveFooterFile(path);

    }
    public void saveToCheckFile(String hidden_block) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(CheckFileReport, true));
        writer.append(MD5(hidden_block)+"\n");
        writer.close();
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
    public void saveBodyFile(String content, String hidden_block, String block, String CurrentActivity, String path, String CurrentActivityName, String ParentActivity) throws IOException {
        writeFile("<div class=\"card-body\"><p>"+block+"</p>");
        writeFile("<div class=\"modal fade\" id=\"id_"+MD5(block)+"\" tabindex=\"-1\" role=\"dialog\" aria-labelledby=\"exampleModalLongTitle\" aria-hidden=\"true\">\n" +
                "  <div class=\"modal-dialog\" role=\"document\">\n" +
                "    <div class=\"modal-content\">\n" +
                "      <div class=\"modal-header\">\n" +
                "        <h5 class=\"modal-title\" id=\"exampleModalLongTitle\">Code</h5>\n" +
                "        <button type=\"button\" class=\"close\" data-dismiss=\"modal\" aria-label=\"Close\">\n" +
                "          <span aria-hidden=\"true\">&times;</span>\n" +
                "        </button>\n" +
                "      </div>\n" +
                "      <div class=\"modal-body\"><pre><code class=\"java\">"+content+"</code></pre></div>\n" +
                "      <div class=\"modal-footer\">\n" +
                "        <button type=\"button\" class=\"btn btn-secondary\" data-dismiss=\"modal\">Close</button>\n" +
                "        <button type=\"button\" class=\"btn btn-primary\">Save changes</button>\n" +
                "      </div>\n" +
                "    </div>\n" +
                "  </div>\n" +
                "</div><button type=\"button\" class=\"btn btn-primary\" data-toggle=\"modal\" data-target=\"#id_"+MD5(block)+"\">\n" +
                "  Get code\n" +
                "</button><br><br>");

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

        BufferedWriter writer2 = new BufferedWriter(new FileWriter(CheckFileReport, false));
        writer2.append("");
        writer2.close();
    }
    public static void writeFile(String text) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FileReport, true));
        writer.append(text+"\n");
        writer.close();
    }
    public static void start() throws IOException {
        writeFile("<html><head><title>REPORT bugs</title><link rel=\"stylesheet\"\n" +
                "      href=\"https://highlightjs.org/static/demo/styles/agate.css\">\n" +
                "<script src=\"//cdnjs.cloudflare.com/ajax/libs/highlight.js/9.18.1/highlight.min.js\"></script><script src=\"https://code.jquery.com/jquery-3.4.1.slim.min.js\" integrity=\"sha384-J6qa4849blE2+poT4WnyKhv5vZF5SrPo0iEjwBvKU7imGFAV0wwj1yYfoRSJoZ+n\" crossorigin=\"anonymous\"></script>\n" +
                "<script src=\"https://cdn.jsdelivr.net/npm/popper.js@1.16.0/dist/umd/popper.min.js\" integrity=\"sha384-Q6E9RHvbIyZFJoft+2mJbHaEWldlvI9IOYy5n3zV9zzTtmI3UksdQRVvoxMfooAo\" crossorigin=\"anonymous\"></script>\n" +
                "<script src=\"https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/js/bootstrap.min.js\" integrity=\"sha384-wfSDF2E50Y2D1uUdj0O3uMBJnjuUD4Ih7YwaYd1iqfktj0Uod8GCExl3Og8ifwB6\" crossorigin=\"anonymous\"></script><link rel=\"stylesheet\" href=\"https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css\" integrity=\"sha384-Vkoo8x4CGsO3+Hhxv8T/Q5PaXtkKtu6ug5TOeNV6gBiFeWPGFN9MuhOf23Q9Ifjh\" crossorigin=\"anonymous\">" +
                "<style>.modal-dialog{max-width:1280px;width:100%;}</style><script>hljs.initHighlightingOnLoad();</script>" +
                "<body>");
    }
    public static void finish() throws IOException {
        writeFile("</body></html>");
    }
    public static Boolean existInFile(String text){
        text = MD5(text);
        final String files = CheckFileReport;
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
//        if (fileContents.contains("<div style=\"display:none\">"+text+"</div>") || fileContents.contains(text) ) {
//            return true;
//        }else{
//            return false;
//        }
        if (fileContents.contains(text)) {
            return true;
        }else{
            return false;
        }
    }
}
