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


    static String FileReport = SearchBug.pathToProjectDir+"src/main/resources/results/report.html";
    static String CheckFileReport = SearchBug.pathToProjectDir+"src/main/resources/results/checkFile.txt";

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
//        writeFile("</div><br>");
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
        if(ParentActivity != ""){
//            writeFile("<div class=\"activity_names\">"+CurrentActivityName+" | Parent: "+ParentActivity+"</div>");
            writeFile("<div class=\"activity_names\">");
            writeFile("<ul>");
            writeFile("<li>Current: <span>"+CurrentActivityName+"</span></li>");
            writeFile("<li>Parent: <span>"+ParentActivity+"</span></li>");
            writeFile("</ul>");
            writeFile("</div>");
        }else{
            writeFile("<div class=\"activity_names\">");
            writeFile("<ul>");
            writeFile("<li>Current: <span>"+CurrentActivityName+"</span></li>");
            writeFile("</ul>");
            writeFile("</div>");
        }

        writeFile("<div class=\"n p\">\n" +
                "                        <div class=\"ab ac ae af ag dg ai aj ddddd\">\n" +
                "                            <h2 id=\"61b5\" style=\"font-size: 17px;\" class=\"eb di dj bi bj ec ed ee ef eg eh ei ej ek el em en eo ep eq er bm\"><b>Found in the file </b><span style=\"font-size: 15px;display: inline-block;overflow: inherit;\" class=\"bi bj bk bl aw fd fe at au av bm\">"+path+"</span></h2>                                    <p  id=\"181d\" class=\"gk gl dj gm b ec hr go gp ef hs gr gs gt ht ek gv gw hu en gy gz hv eq hb hc db aq\" data-selectable-paragraph=\"\">\n" +
                "                            <pre style=\"display: block;\">\n" +
                "                                      <code class=\"java\">"+content+"</code>\n" +
                "                                    </pre>\n" +
//                "                            <p id=\"f911\" class=\"gk gl dj gm b ec gn go gp ef gq gr gs gt gu ek gv gw gx en gy gz eq hb hc db aq\" data-selectable-paragraph=\"\">\n" +
//                "                                Source : <a href=\"https://github.com/payloadbox/sql-injection-payload-list\" class=\"ci fx jc jd je jf\" rel=\"noopener nofollow\">https://github.com/payloadbox/sql-injection-payload-list</a>\n" +
//                "                            </p>\n" +
                "                        </div>\n" +
                "                        <div style=\"display:none\">"+hidden_block+"</div>\n" +
                "                    </div>");
//        writeFile("<div style=\"display:none\">"+hidden_block+"</div>");


//        writeFile("<div class=\"card-body\"><p>"+block+"</p>");
//        writeFile("<div class=\"modal fade\" id=\"id_"+MD5(block)+"\" tabindex=\"-1\" role=\"dialog\" aria-labelledby=\"exampleModalLongTitle\" aria-hidden=\"true\">\n" +
//                "  <div class=\"modal-dialog\" role=\"document\">\n" +
//                "    <div class=\"modal-content\">\n" +
//                "      <div class=\"modal-header\">\n" +
//                "        <h5 class=\"modal-title\" id=\"exampleModalLongTitle\">Code</h5>\n" +
//                "        <button type=\"button\" class=\"close\" data-dismiss=\"modal\" aria-label=\"Close\">\n" +
//                "          <span aria-hidden=\"true\">&times;</span>\n" +
//                "        </button>\n" +
//                "      </div>\n" +
//                "      <div class=\"modal-body\"><pre><code class=\"java\">"+content+"</code></pre></div>\n" +
//                "      <div class=\"modal-footer\">\n" +
//                "        <button type=\"button\" class=\"btn btn-secondary\" data-dismiss=\"modal\">Close</button>\n" +
//                "        <button type=\"button\" class=\"btn btn-primary\">Save changes</button>\n" +
//                "      </div>\n" +
//                "    </div>\n" +
//                "  </div>\n" +
//                "</div><button type=\"button\" class=\"btn btn-primary\" data-toggle=\"modal\" data-target=\"#id_"+MD5(block)+"\">\n" +
//                "  Get code\n" +
//                "</button><br><br>");

//        writeFile("<div style=\"display:none\">"+hidden_block+"</div>");
//        if(!ParentActivity.isEmpty()){
////            writeFile("<p class=\"text-info\"><b>Parent Activity name</b> >> "+ParentActivity+"</p>");
//            writeFile("<p class=\"text-info\"><b>Parent Activity name</b> >> <span style=\"user-select: all;\">"+ ParentActivity+"</span></p>");
//        }else{
//            writeFile("<p class=\"text-info\"><b>Activity name</b> >> <span style=\"user-select: all;\">"+ CurrentActivityName+"</span></p>");
//        }
//        writeFile("</div>");

    }

    public void saveHeaderLog(String path, String id_app){
        System.out.println("APP ID: " + id_app);
//        System.out.println(path);
        System.out.println(Strings.repeat("=", path.length()));
    }
    public void saveHeaderFile(String path, String id_app) throws IOException {
//        writeFile("<div class=\"ac_name\"></div>");
//        writeFile("<div class=\"card-header\"><strong>APP ID: </strong><span style=\"user-select: all;\">" + id_app+"</span>   <a target=\"_blank\"  href=\"https://play.google.com/store/apps/details?id="+id_app+"\"><em class=\"badge badge-info\">Google Play</em></a> <input type=\"checkbox\"></div>");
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
    public static void addRow(String text) throws IOException {
        writeFile(text);
    }
    public static void addText(String id_app, String title) throws IOException {
        writeFile("<div class=\"n p line-row\">\n" +
                "<div style=\"margin-bottom: 10px;\" class=\"ab ac ae af ag dg ai aj ddddd\">\n" +
                "<div><h1 style=\"font-size: 30px;\" id=\"44fc\" class=\"dh di dj dk b dl dm dn do dp dq dr ds dt du dv dw dx dy dz ea aq\">"+id_app+"</h1></div>\n" +
                "</div>\n" +
                "</div>");
        writeFile("                    <div class=\"n p\">\n" +
                "                        <div class=\"ab ac ae af ag dg ai aj ddddd\">\n" +
                "                            <h2 id=\"c68a\" class=\"hd he dj bi hf hg hh go hi hj gr hk hl ek hm hn en ho hp eq hq aq\" data-selectable-paragraph=\"\">"+title+"</h2>\n" +
                "                        </div>\n" +
                "                    </div>");


    }
    public static void start() throws IOException {
        writeFile("<!DOCTYPE html>\n" +
                "<html lang=\"en\" data-rh=\"lang\">\n" +
                "<head>\n" +
                "    <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\" />\n" +
                "    <title>Report #</title>\n" +
                "    <meta data-rh=\"true\" name=\"viewport\" content=\"width=device-width,minimum-scale=1,initial-scale=1\" />\n" +
                "    <link data-rh=\"true\" rel=\"search\" type=\"application/opensearchdescription+xml\" title=\"Medium\" href=\"https://medium.com/osd.xml\" />\n" +
                "    <link data-rh=\"true\" rel=\"apple-touch-icon\" sizes=\"152x152\" href=\"https://cdn-images-1.medium.com/fit/c/152/152/1*8I-HPL0bfoIzGied-dzOvA.png\" />\n" +
                "    <link data-rh=\"true\" rel=\"apple-touch-icon\" sizes=\"120x120\" href=\"https://cdn-images-1.medium.com/fit/c/120/120/1*8I-HPL0bfoIzGied-dzOvA.png\" />\n" +
                "    <link data-rh=\"true\" rel=\"apple-touch-icon\" sizes=\"76x76\" href=\"https://cdn-images-1.medium.com/fit/c/76/76/1*8I-HPL0bfoIzGied-dzOvA.png\" />\n" +
                "    <link data-rh=\"true\" rel=\"apple-touch-icon\" sizes=\"60x60\" href=\"https://cdn-images-1.medium.com/fit/c/60/60/1*8I-HPL0bfoIzGied-dzOvA.png\" />\n" +
                "    <link data-rh=\"true\" rel=\"mask-icon\" href=\"https://cdn-static-1.medium.com/_/fp/icons/monogram-mask.KPLCSFEZviQN0jQ7veN2RQ.svg\" color=\"#171717\" />\n" +
                "    <link data-rh=\"true\" rel=\"author\" href=\"https://medium.com/@ismailtasdelen\" />\n" +
                "    <link data-rh=\"true\" rel=\"canonical\" href=\"https://medium.com/@ismailtasdelen/sql-injection-payload-list-b97656cfd66b\" />\n" +
                "    <link data-rh=\"true\" rel=\"alternate\" href=\"android-app://com.medium.reader/https/medium.com/p/b97656cfd66b\" />\n" +
                "    <link data-rh=\"true\" rel=\"icon\" href=\"https://cdn-static-1.medium.com/_/fp/icons/favicon-rebrand-medium.3Y6xpZ-0FSdWDnPM3hSBIA.ico\" />\n" +
                "    <link rel=\"stylesheet\" href=\"./style.css\">\n" +
                "    <link rel=\"stylesheet\" href=\"https://cdn.jsdelivr.net/gh/highlightjs/cdn-release@10.1.2/build/styles/androidstudio.min.css\">\n" +
                "    <script src=\"https://cdnjs.cloudflare.com/ajax/libs/highlight.js/10.1.2/highlight.min.js\"></script>\n" +
                "    <script src=\"https://code.jquery.com/jquery-3.4.1.slim.min.js\" integrity=\"sha384-J6qa4849blE2+poT4WnyKhv5vZF5SrPo0iEjwBvKU7imGFAV0wwj1yYfoRSJoZ+n\" crossorigin=\"anonymous\"></script>\n" +
                "    <script src=\"https://cdn.jsdelivr.net/npm/popper.js@1.16.0/dist/umd/popper.min.js\" integrity=\"sha384-Q6E9RHvbIyZFJoft+2mJbHaEWldlvI9IOYy5n3zV9zzTtmI3UksdQRVvoxMfooAo\" crossorigin=\"anonymous\"></script>\n" +
                "    <script src=\"https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/js/bootstrap.min.js\" integrity=\"sha384-wfSDF2E50Y2D1uUdj0O3uMBJnjuUD4Ih7YwaYd1iqfktj0Uod8GCExl3Og8ifwB6\" crossorigin=\"anonymous\"></script>\n" +
                "    <link rel=\"stylesheet\" href=\"https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css\" integrity=\"sha384-Vkoo8x4CGsO3+Hhxv8T/Q5PaXtkKtu6ug5TOeNV6gBiFeWPGFN9MuhOf23Q9Ifjh\" crossorigin=\"anonymous\">\n" +
                "    <script>hljs.initHighlightingOnLoad();</script>\n" +
                "</head>\n" +
                "<body>\n" +
                "<div id=\"root\">\n" +
                "    <div class=\"a b c\">\n" +
                "        <article class=\"meteredContent\">\n" +
                "            <div>\n" +
                "                <section class=\"db dc dd de df\">\n" +
                "                    ");

    }
    public static void finish() throws IOException {
        writeFile("                </section>\n" +
                "            </div>\n" +
                "        </article>\n" +
                "\n" +
                "    </div>\n" +
                "</div>\n" +
                "</body>\n" +
                "</html>");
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
