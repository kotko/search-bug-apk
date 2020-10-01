package me.kotko.searchbugapk.support;

import me.kotko.searchbugapk.searchscripts.*;
import me.kotko.searchbugapk.searchscripts.v2.*;
import me.kotko.searchbugapk.support.ReadManifest;

import java.io.*;
import java.time.format.SignStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;

public class SearchBug {

    public static String MD5(String str) {
        byte[] encodedBytes = Base64.getEncoder().encode(str.getBytes());
//            System.out.println("encodedBytes " + new String(encodedBytes));
        return new String(encodedBytes);
    }

    public static String USERNAME = "kotko";
    public static String pathToProjectDir = "/Users/"+SearchBug.USERNAME+"/Documents/BUGS/SCRIPTS/search-bug-apk/";


    ArrayList<String> arrlist = new ArrayList<String>();
    public String ManifestFile, id_app, Sources;

    public static void Log(String message){
        System.out.println(message);
    }

    public SearchBug(HashMap<String, String> params) throws IOException {
        this.Sources = params.get("sources");

        String runs = "12";


        if(runs.equals("12")){
            arrlist.add("uk.co.club.costa.costa");
            arrlist.add("pl.costacoffee.club");
            arrlist.add("com.webbytes.costacoffee");
            arrlist.add("lv.costa.costacoffee");
            arrlist.add("com.fundingsocieties.fundingsocieties");
            arrlist.add("com.fundingsocieties.borrower");
            arrlist.add("com.moonactive.coinmaster");
            arrlist.add("SP_3.7.0-release");
            arrlist.add("Consumer_3.2.0-release");
        }else if(runs.equals("pop")){
//            ArrayList<String> result = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader(SearchBug.pathToProjectDir+"src/main/resources/results/apk_ids.txt"))) {
                while (br.ready()) {
                    arrlist.add(br.readLine());
                }
            }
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
//        SaveReportBug SaveReport = new SaveReportBug();
        SaveReportBug.start();

        for (int counter = 0; counter < arrlist.size(); counter++) {
//                if(counter == 0){

//                }
//            if(counter >= 0 && counter <= 50) {
                String id_app = arrlist.get(counter);
//                SaveReportBug.addText(id_app, "TEXT");
                System.out.println(counter+" >>>  "+id_app);
                File AppDir = new File(Sources+id_app+"/");
                Search(AppDir, id_app, counter+":"+id_app);
//            }
        }
        SaveReportBug.finish();



    }


    public static void Search(File projectDir, String id_app, String counter) throws IOException {

        String ManifestFile = projectDir+"/resources/AndroidManifest.xml";
        ArrayList ActivityList = ReadManifest.main(ManifestFile, id_app, false);
        ArrayList ServicesList = ReadManifestServices.main(ManifestFile, id_app, false);
        ArrayList ProvidersList = ReadManifestProviders.main(ManifestFile, id_app, false);
//        System.out.println(ActivityList.size());
//        SearchWebviewBug SearchWebview = new SearchWebviewBug(projectDir, id_app, ActivityList);

//        SearchFragmentBug SearchFragment = new SearchFragmentBug(projectDir, id_app, ActivityList);

//        SearchFileBug SearchFile = new SearchFileBug(projectDir, id_app, ActivityList);

//        SearchOtherBug SearchOther = new SearchOtherBug(projectDir, id_app, ProvidersList);
//
//        SearchPopBug SearchPop = new SearchPopBug(projectDir, id_app, ActivityList);

//        SearchZipBug SearchZip = new SearchZipBug(projectDir, id_app);

//        SearchBroadcastBug SearchBroadcast = new SearchBroadcastBug(projectDir, id_app, ActivityList);

//        SearchProvidersBug SearchProviders = new SearchProvidersBug(projectDir, id_app, ProvidersList);

//        SearchServicesBug SearchServices = new SearchServicesBug(projectDir, id_app, ServicesList);

        SaveReportBug.addText(id_app, "Ability to start arbitrary fragments");
        StartArbitraryFragmentsBug StartArbitraryFragments = new StartArbitraryFragmentsBug(projectDir, id_app, ActivityList);

        SaveReportBug.addText(id_app, "Ability to start arbitrary components");
        StartArbitraryComponentsBug StartArbitraryComponents = new StartArbitraryComponentsBug(projectDir, id_app, ActivityList);

    }
}
