import me.kotko.searchbugapk.support.SaveReportBug;
import me.kotko.searchbugapk.support.SearchBug;

import java.util.HashMap;

public class Main {

    public  static String sources = "/Users/kot0x1/Documents/hackerone/sources/";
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

//        this.run(SearchTypeSearchFile);
        SaveReportBug.cleanFile();
        SearchBug SearchBug = new SearchBug(params);

    }

//    public void onStart(){
//        for (SearchType type : SearchType.values()) {
//            this.run(type);
//        }
//    }
//
//    public static void run(String SearchType){
//        switch (SearchType){
//            case "SearchFile":
//                System.out.println(SearchType);
//                break;
//            case "Action":
//                System.out.println(SearchType);
//                break;
//            case "Webview":
//                System.out.println(SearchType);
//                break;
//        }
//    }
}