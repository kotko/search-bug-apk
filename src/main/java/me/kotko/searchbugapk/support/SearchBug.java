package me.kotko.searchbugapk.support;

import me.kotko.searchbugapk.searchscripts.*;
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
            arrlist.add("com.cleanmaster.security");
//            arrlist.add("com.limebike");
//            arrlist.add("com.banksimple");
//            arrlist.add("com.ibotta.android");
//            arrlist.add("com.tripadvisor.tripadvisor");
//            arrlist.add("com.tripadvisor.android.vr.owner");
//            arrlist.add("au.com.seek");
//            arrlist.add("com.okta.android.auth");
//            arrlist.add("com.okta.android.mobile.oktamobile");
//            arrlist.add("com.acorns.android");
//            arrlist.add("net.skyscanner.android.main");
//            arrlist.add("com.authy.authy");
//            arrlist.add("com.netflix.mediaclient");
//            arrlist.add("com.usaa.mobile.android.usaa");
//            arrlist.add("com.devexperts.tdmobile.platform.android.thinkorswim");
//            arrlist.add("com.trello");
//            arrlist.add("com.binance.dev");
//            arrlist.add("com.arlo.app");
//            arrlist.add("jp.moneytree.moneytree");
//            arrlist.add("com.etsy.android");
//            arrlist.add("com.kohls.mcommerce.opal");
//            arrlist.add("com.gojek");
//            arrlist.add("com.squareup");
//            arrlist.add("com.squareup.cash");
//            arrlist.add("com.alaraby");
//            arrlist.add("com.iHorizons");
//            arrlist.add("com.teslamotors.tesla");
//            arrlist.add("com.indeed.jobsnearby");
//            arrlist.add("com.indeed.androidemployers");
//            arrlist.add("com.indeed.android.jobsearch");

//            arrlist.add("com.deliveroo.driverapp");
//            arrlist.add("com.flickr.android");
//            arrlist.add("com.grabtaxi.passenger");
//            arrlist.add("com.airbnb.android");
//            arrlist.add("com.creditkarma.mobile");
//            arrlist.add("com.kayak.android");
//            arrlist.add("com.lyft.android.driver");
//            arrlist.add("com.motivateco.gobike");
//            arrlist.add("com.xoom.android.app");
//            arrlist.add("com.starbucks.mobilecard");
//            arrlist.add("com.quora.android");
//            arrlist.add("com.shipt.shopper");
//            arrlist.add("com.grammarly.android.keyboard");
//            arrlist.add("com.fanduel.android.self");
//            arrlist.add("org.kurbo.app");
//            arrlist.add("com.weightwatchers.mobile");
//            arrlist.add("com.Hyatt.hyt");
//            arrlist.add("com.shipt.groceries");
//            arrlist.add("com.paypal.merchant.client");
//            arrlist.add("com.paypal.android.p2pmobile");
//            arrlist.add("com.venmo");
//            arrlist.add("com.paypal.here");
//            arrlist.add("com.grabtaxi.driver2");
//            arrlist.add("com.grab.merchant");
//            arrlist.add("com.grabpay.merchant");
//            arrlist.add("com.aligntech.myinvisalign");
//            arrlist.add("us.zoom.videomeetings");
//            arrlist.add("com.appian.android");
//            arrlist.add("com.box.android");
//            arrlist.add("com.airgoat.goat");
//            arrlist.add("com.skypicker.main");
//            arrlist.add("com.magisto");
//            arrlist.add("com.ecobee.athenamobile");
//            arrlist.add("com.therealreal.app");
//            arrlist.add("com.wolt.android");
//            arrlist.add("com.bigcartel.pocketshop");
//            arrlist.add("com.coupa.android.coupamobile");
//            arrlist.add("jp.eure.android.pairs");
//            arrlist.add("com.MAXgo");
//            arrlist.add("com.HBO");
//            arrlist.add("com.hbo.hbonow");
//            arrlist.add("com.urbanclap.urbanclap");
//            arrlist.add("com.urbanclap.provider");
//            arrlist.add("com.instacart.client");
//            arrlist.add("com.bankeen");
//            arrlist.add("com.robinhood.android");
//            arrlist.add("com.ubercab.jumpstarter");
//            arrlist.add("com.ubercab.eats");
//            arrlist.add("com.ubercab.driver");
//            arrlist.add("com.jumpmobility");
//            arrlist.add("com.ubercab.fleet");
//            arrlist.add("com.ubercab.uberworks.worker");
//            arrlist.add("com.ubercab.freight");
//            arrlist.add("com.deliveroo.orderapp");
//            arrlist.add("com.valvesoftware.android.steam.community");
//            arrlist.add("com.glassdoor.app");
//            arrlist.add("com.ecobee.emsmobile");
//            arrlist.add("com.aligntech.mpu");
//            arrlist.add("com.itero.iteroscanner");
//            arrlist.add("br.aligntech.myinvisalignsmile");
//            arrlist.add("br.aligntech.consultation");
//            arrlist.add("com.aligntech.clinicalstudy");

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

//            if(counter >= 0 && counter <= 50) {
                String id_app = arrlist.get(counter);
                System.out.println(counter+" >>>  "+id_app);
                File AppDir = new File(Sources+id_app+"/");
                Search(AppDir, id_app, counter+":"+id_app);
//            }
        }
        SaveReportBug.finish();



    }


    public static void Search(File projectDir, String id_app, String counter) {

        String ManifestFile = projectDir+"/resources/AndroidManifest.xml";
        ArrayList ActivityList = ReadManifest.main(ManifestFile, id_app, false);
        ArrayList ServicesList = ReadManifestServices.main(ManifestFile, id_app, false);
        ArrayList ProvidersList = ReadManifestProviders.main(ManifestFile, id_app, false);
//        System.out.println(ProvidersList);

//        SearchWebviewBug SearchWebview = new SearchWebviewBug(projectDir, id_app, ServicesList);

//        SearchFileBug SearchFile = new SearchFileBug(projectDir, id_app, ActivityList);

        SearchOtherBug SearchOther = new SearchOtherBug(projectDir, id_app, ActivityList);

//        SearchBroadcastBug SearchBroadcast = new SearchBroadcastBug(projectDir, id_app, ActivityList);

//        SearchProvidersBug SearchProviders = new SearchProvidersBug(projectDir, id_app, ProvidersList);

//        SearchServicesBug SearchServices = new SearchServicesBug(projectDir, id_app, ServicesList);
    }
}
