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


        if(runs.equals("1")){
            arrlist.add("com.airbnb.android");
            arrlist.add("com.graymatrix.did");
            arrlist.add("io.voodoo.crowdcity");
            arrlist.add("com.outfit7.movingeye.swampattack");
            arrlist.add("tv.accedo.airtel.wynk");
            arrlist.add("ru.ok.android");
            arrlist.add("com.spotify.music");
            arrlist.add("com.vimeo.android.videoapp");
            arrlist.add("ru.ok.messages");
            arrlist.add("ru.ok.android");
            arrlist.add("com.dropbox.android");
            arrlist.add("me.lyft.android");
            arrlist.add("com.grab.food.dax");
            arrlist.add("com.grabtaxi.passenger");
            arrlist.add("com.pinterest");
            arrlist.add("com.paypal.android.p2pmobile");
            arrlist.add("com.paypal.here");
            arrlist.add("com.paypal.merchant.client");
            arrlist.add("com.snapchat.android");
            arrlist.add("com.teslamotors.tesla");
            arrlist.add("com.tinder");
            arrlist.add("com.vkontakte.android");
            arrlist.add("com.vk.admin");
            arrlist.add("com.vk.quiz");
            arrlist.add("com.xoom.android.app");
            arrlist.add("com.venmo");
            arrlist.add("com.grabtaxi.driver2");
            arrlist.add("com.lyft.android.driver");
            arrlist.add("com.fitbit.FitbitMobile");
            arrlist.add("com.dropbox.paper");
            arrlist.add("com.spotify.s4a");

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
        SaveReportBug SaveReport = new SaveReportBug();
        SaveReport.start();
        for (int counter = 0; counter < arrlist.size(); counter++) {
//            if(counter >= 0 && counter <= 110) {
                String id_app = arrlist.get(counter);

                System.out.println(id_app + "  " + counter);

                File AppDir = new File(Sources+id_app+"/");

                Search(AppDir, id_app, counter+":"+id_app);

//            }
        }
        SaveReport.finish();



    }


    public static void Search(File projectDir, String id_app, String counter) {

        String ManifestFile = projectDir+"/resources/AndroidManifest.xml";
        ArrayList ActivityList = ReadManifest.main(ManifestFile, id_app, false);


        SearchWebviewBug SearchWebview = new SearchWebviewBug(projectDir, id_app, ActivityList);
        SearchOtherBug SearchOther = new SearchOtherBug(projectDir, id_app, ActivityList);
//        SearchBroadcastBug SearchBroadcast = new SearchBroadcastBug(projectDir, id_app, ActivityList);


//        ArrayList ActivityListAll = ReadManifest.main(ManifestFile, id_app, true);



        ArrayList ProvidersList = ReadManifestProviders.main(ManifestFile, id_app, false);

        SearchProvidersBug SearchProviders = new SearchProvidersBug(projectDir, id_app, ProvidersList);

//        System.out.println(counter);


    }
}
