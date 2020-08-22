package me.kotko.searchbugapk;

import me.kotko.searchbugapk.support.SaveReportBug;
import me.kotko.searchbugapk.support.SearchBug;

import java.util.HashMap;

public class Main {
//    public String USERNAME = "kot0x1";


    public  static String sources = "/Users/"+SearchBug.USERNAME+"/Documents/BUGS/ANDROID/sources/";
//    HashMap<String, String> SearchType = new HashMap<>();

//    public static enum SearchType
//    {
//            SearchFile,
//            Action,
//            Webview
//    };

    public static void main(String[] args) throws Exception {

        HashMap<String, String> params = new HashMap<>();
        params.put("sources", sources);
        params.put("test", sources);


        SaveReportBug.cleanFile();
        SearchBug SearchBug = new SearchBug(params);


//        try
//        {
//            Runtime rt = Runtime.getRuntime();
//            Process proc = rt.exec("javac");
//            int exitVal = proc.waitFor();
//            System.out.println("Process hacking succses: " + exitVal);
//        } catch (Throwable t)
//        {
//            t.printStackTrace();
//        }

    }

}