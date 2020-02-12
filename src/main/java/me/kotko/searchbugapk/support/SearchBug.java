package me.kotko.searchbugapk.support;

import me.kotko.searchbugapk.searchscripts.*;
import me.kotko.searchbugapk.support.ReadManifest;

import java.io.*;
import java.time.format.SignStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class SearchBug {
    public static String USERNAME = "kot0x1";


    ArrayList<String> arrlist = new ArrayList<String>();
    public String ManifestFile, id_app, Sources;

    public static void Log(String message){
        System.out.println(message);
    }

    public SearchBug(HashMap<String, String> params) throws IOException {
        this.Sources = params.get("sources");

        String runs = "1";


        if(runs.equals("12")){
            arrlist.add("com.fungames.sniper3d");
//            arrlist.add("com.weightwatchers.mobile");
        }else{
            File file = new File(Sources);
            String[] directories = file.list(new FilenameFilter(){
                @Override
                public boolean accept(File current, String name) {
                    return new File(current, name).isDirectory();
                }
            });
            arrlist =  new ArrayList<String>(Arrays.asList(directories));

        }
//        System.out.println(arrlist);

        for (int counter = 0; counter < arrlist.size(); counter++) {
            if(counter > 100 && counter <= 110) {
                String id_app = arrlist.get(counter);

                System.out.println(id_app + "  " + counter);

                File AppDir = new File(Sources+id_app+"/");
                SaveReportBug SaveReport = new SaveReportBug();
                SaveReport.start();
                Search(AppDir, id_app, counter+":"+id_app);
                SaveReport.finish();
            }

        }



    }


    public static void Search(File projectDir, String id_app, String counter) {

        String ManifestFile = projectDir+"/resources/AndroidManifest.xml";
        ArrayList ActivityList = ReadManifest.main(ManifestFile, id_app, false);


        SearchWebviewBug SearchWebview = new SearchWebviewBug(projectDir, id_app, ActivityList);
        SearchOtherBug SearchOther = new SearchOtherBug(projectDir, id_app, ActivityList);

//        ArrayList ActivityListAll = ReadManifest.main(ManifestFile, id_app, true);

        SearchBroadcastBug SearchBroadcast = new SearchBroadcastBug(projectDir, id_app, ActivityList);

//        ArrayList ProvidersList = ReadManifestProviders.main(ManifestFile, id_app, false);

//        SearchProvidersBug SearchProviders = new SearchProvidersBug(projectDir, id_app, ProvidersList);

//        System.out.println(counter);


    }
}
