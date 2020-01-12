package me.kotko.searchbugapk.support;

import me.kotko.searchbugapk.support.ReadManifest;
import me.kotko.searchbugapk.searchscripts.SearchWebviewBug;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class SearchBug {
    ArrayList<String> arrlist = new ArrayList<String>();
    public String ManifestFile, id_app, Sources;

    public static void Log(String message){
        System.out.println(message);
    }

    public SearchBug(HashMap<String, String> params){
        this.Sources = params.get("sources");

        String runs = "1";


        if(runs.equals("12")){
//            arrlist.add("com.airbnb.android");
//            arrlist.add("app-release");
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

        for (int counter = 0; counter < arrlist.size(); counter++) {
            String id_app = arrlist.get(counter);
//            System.out.println(Sources+id_app+"/");
            File AppDir = new File(Sources+id_app+"/");
            Search(AppDir, id_app);
        }
//        ArrayList<String> arrlist = new ArrayList<String>();
//
//        arrlist.add("app-release");
//        for (int counter = 0; counter < arrlist.size(); counter++) {
//            String id_app = arrlist.get(counter);
//            File AppDir = new File(Sources+id_app+"/");
//            Search(AppDir, id_app);
//
//        }


//        String ManifestFile =





    }


    public static void Search(File projectDir, String id_app) {

        String ManifestFile = projectDir+"/resources/AndroidManifest.xml";
        ArrayList ActivityList = ReadManifest.main(ManifestFile, id_app);
//        Log(ActivityList.toString());

        SearchWebviewBug SearchWebview = new SearchWebviewBug(projectDir, id_app, ActivityList);
//
//        System.out.println("APP ID: "+ id_app);

//        System.out.println("Manifest: "+ ManifestApp);
//        System.out.println();
//
//
//        ArrayList ActivityList = ReadManifest.main(ManifestApp);

    }
}
