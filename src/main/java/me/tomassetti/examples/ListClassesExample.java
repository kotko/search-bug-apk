package me.tomassetti.examples;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.ImportDeclaration;
import com.github.javaparser.ast.PackageDeclaration;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import com.github.javaparser.metamodel.ImportDeclarationMetaModel;
import com.google.common.base.Strings;
import me.tomassetti.support.DirExplorer;
import org.w3c.dom.Node;
//import sun.tools.java.ClassDeclaration;

import java.io.*;
import java.util.*;


public class ListClassesExample {
    public static void listClasses(File projectDir, String id_app) {




        System.out.println("APP ID: "+ id_app);
        String ManifestApp = "/Users/kot0x1/Documents/hackerone/sources/"+id_app+"/resources/AndroidManifest.xml";
        System.out.println("Manifest: "+ ManifestApp);
        System.out.println();


        ArrayList ActivityList = ReadManifest.main(ManifestApp);
        System.out.println(ActivityList);

        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {






            try {
                new VoidVisitorAdapter<Object>() {
                    @Override
                    public void visit(MethodDeclaration n, Object arg) {
                        super.visit(n, arg);






















                        try {
                            new VoidVisitorAdapter<Object>() {
                                @Override
                                public void visit(MethodCallExpr nn, Object arg) {
                                    super.visit(nn, arg);

                                    if(nn.getName().toString().equals("getData") || nn.getName().toString().equals("getDataString")){
                                        String field = nn.getArguments().get(0).toString();
//                                        if(field.matches(".*getStringExtra.*")) {
//                                            System.out.println(nn);
//                                        }



                                        String[] bits = path.split("/");
                                        String ActivityNameString = bits[bits.length-1];
                                        String ActivityName = ActivityNameString.replace(".java", "");


                                        final String files = "out1.txt";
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

                                        if(!fileContents.contains(path)) {
                                            if (ActivityList.contains(ActivityName)) {
                                                try {
                                                    writeFile2("APP ID: " + id_app);
                                                    writeFile2(path);
                                                    writeFile2(Strings.repeat("=", path.length()));
                                                } catch (IOException e) {
                                                    e.printStackTrace();
                                                }


                                                try {
                                                    writeFile2(nn.getParentNode().toString());
//                                                if (ActivityList.contains(ActivityName)) {
                                                    System.out.println("Found potential vulnalabrity (Activity exported)");
                                                    writeFile2("Found potential vulnalabrity (Activity exported)");
//                                                }
                                                } catch (IOException e) {
                                                    e.printStackTrace();
                                                }


                                                try {
                                                    writeFile2("");
                                                } catch (IOException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        }


                                    }else if(nn.getName().toString().equals("getStringExtra") || nn.getName().toString().equals("getQueryParameter")){
//                                    if(nn.getName().toString().equals("getParcelableExtra") || nn.getName().toString().equals("getParcelable")){
                                        String field = nn.getArguments().get(0).toString();
                                        if(field.matches(".*(?i)(webview|web|browser|link|deeplink|url).*")){
//                                            System.out.println("APP ID: "+ id_app);
//                                            System.out.println(path);
//                                            System.out.println(Strings.repeat("=", path.length()));
//                                            try {
//                                                new VoidVisitorAdapter<Object>() {
//                                                    @Override
//                                                    public void visit(MethodCallExpr nnn, Object arg) {
//                                                        super.visit(nnn, arg);


                                                        String[] bits = path.split("/");
                                                        String CurrentActivityss = bits[bits.length-1];
                                                        String CurrentActivitys = CurrentActivityss.replace(".java", "");










//                                                        System.out.println(ActivityName);
//                                                        System.out.println(path);

                                                         String ActivityNames = path.replace(".java", "");
//                                                         String ActivityNames = path;
                                                            ActivityNames = ActivityNames.replace("/sources/", "");
                                                            String ActivityNamess = ActivityNames.replace("/", ".");
//                                                        System.out.println(ActivityNames);


//                                                        String[] bitss = path.split("/");
//                                                        String ActivityNameString = bitss[bitss.length-1];
//                                                        String ActivityName = ActivityNameString.replace(".java", "");


//                                                        if(!fileContents.contains(path)) {




                                                            for (int counter = 0; counter < ActivityList.size(); counter++) {
                                                                String curfile = (String) ActivityList.get(counter);
                                                                curfile = projectDir+curfile;




                                                                String[] bitssss = curfile.split("/");
                                                                String handleActivityName = bitssss[bitssss.length-1];
                                                                String handleActivityNamef = handleActivityName.replace(".java", "");
                                                                final String currentacti = handleActivityNamef;


                                                                File curfileFile = new File(curfile);
//                                                                File curfileFile = new File(curfile);
//                                                                writer.write("Test data");
//                                                                System.out.println(curfile);
//                                                                System.out.println("swewewewewe");
//                                                                System.out.println(curfile+" dfddf");



                                                                final String files = "out1.txt";
                                                                String line = null;
                                                                ArrayList<String> fileContents = new ArrayList<>();
                                                                try {
                                                                    FileReader fReader = new FileReader(files);
                                                                    BufferedReader fileBuff = new BufferedReader(fReader);
                                                                    while ((line = fileBuff.readLine()) != null) {
                                                                        line = line.replace("/", ".");
                                                                        fileContents.add(line);
                                                                    }
                                                                    fileBuff.close();
                                                                } catch (Exception e) {
                                                                    System.out.println(e.getMessage());
                                                                }


                                                                try {
                                                                    new VoidVisitorAdapter<Object>() {
                                                                        @Override
                                                                        public void visit(ImportDeclaration n, Object arg) {
                                                                            super.visit(n, arg);


                                                                            String act = n.toString();
                                                                            act = act.replace("import ", "");
                                                                            act = act.replace(";", "");
                                                                            act = act.replace(" ", "");
                                                                            act = act.replace("\n", "");
//                                                                            System.out.println(fileContents);

                                                                            String paths = path.replace("/", ".");

                                                                            if((ActivityList.contains(path) || act.equals(ActivityNamess)) && !fileContents.contains(paths)){

                                                                                try {
                                                                                    System.out.println("APP ID: "+ id_app);
                                                                                    System.out.println(path);
                                                                                    System.out.println(Strings.repeat("=", path.length()));

                                                                                    writeFile2("APP ID: " + id_app);
                                                                                    writeFile2(path);
                                                                                    writeFile2(Strings.repeat("=", path.length()));
                                                                                } catch (IOException e) {
                                                                                    e.printStackTrace();
                                                                                }


                                                                                try {
                                                                                    writeFile2(nn.getParentNode().toString());
                                                                                    writeFile2("Found potential vulnalabrity (Activity exported)");
                    //
                                                                                    if(act.equals(ActivityNamess)){
                                                                                        writeFile2("Parent activity: "+currentacti);
                                                                                    }
                                                                                    System.out.println(nn);
                                                                                    System.out.println("Found potential vulnalabrity (Activity exported)");
                                                                                    if(act.equals(ActivityNamess)){
                                                                                        System.out.println("Parent activity: "+currentacti);
                                                                                    }

                    //                                                                }
                                                                                } catch (IOException e) {
                                                                                    e.printStackTrace();
                                                                                }


                                                                                try {
                                                                                    writeFile2("");

                                                                                    System.out.println();
                                                                                } catch (IOException e) {
                                                                                    e.printStackTrace();
                                                                                }
                                                                            }


                                                                        }
                                                                    }.visit(StaticJavaParser.parse(curfileFile), null);
                                                                    //                System.out.println(); // empty line
                                                                } catch (ParseProblemException | FileNotFoundException e) {
                                                                    new RuntimeException(e);
                                                                }
                                                            }








//                                                        }
//                                                    }
//                                                }.visit(StaticJavaParser.parseMethodDeclaration(n.toString()), null);
//                                            } catch (ParseProblemException e) {
//                                                new RuntimeException(e);
//                                            }





                                        }




                                    }else if(nn.getName().toString().equals("getParcelableExtra") || nn.getName().toString().equals("getParcelable")){
                                        String field = nn.getArguments().get(0).toString();
//                                        if(field.matches(".*getStringExtra.*")) {
//                                            System.out.println(nn);
//                                        }






                                        String[] bits = path.split("/");
                                        String ActivityNameString = bits[bits.length-1];
                                        String ActivityName = ActivityNameString.replace(".java", "");


                                        final String files = "out1.txt";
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

                                        if(!fileContents.contains(path)) {
                                            if (ActivityList.contains(ActivityName)) {
                                                try {
                                                    writeFile2("APP ID: " + id_app);
                                                    writeFile2(path);
                                                    writeFile2(Strings.repeat("=", path.length()));
                                                } catch (IOException e) {
                                                    e.printStackTrace();
                                                }


                                                try {
                                                    writeFile2(nn.getParentNode().toString());
//                                                if (ActivityList.contains(ActivityName)) {
                                                    System.out.println("Found potential vulnalabrity (Activity exported)");
                                                    writeFile2("Found potential vulnalabrity (Activity exported)");
//                                                }
                                                } catch (IOException e) {
                                                    e.printStackTrace();
                                                }


                                                try {
                                                    writeFile2("");
                                                } catch (IOException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        }


                                    }else{

                                    }
                                }
                            }.visit(StaticJavaParser.parseMethodDeclaration(n.toString()), null);
                            //                System.out.println(); // empty line
                        } catch (ParseProblemException e) {
                            new RuntimeException(e);
                        }



                    }
                }.visit(StaticJavaParser.parse(file), null);
//                System.out.println(); // empty line
            } catch (IndexOutOfBoundsException | ParseProblemException | IOException e) {
                new RuntimeException(e);
            }
//
//
        }).explore(projectDir);
    }

    public static void writeFile2(String text) throws IOException {


//        final String file = "out.txt";
//        String line = null;
//        ArrayList<String> fileContents = new ArrayList<>();
//
//        try {
//            FileReader fReader = new FileReader(file);
//            BufferedReader fileBuff = new BufferedReader(fReader);
//            while ((line = fileBuff.readLine()) != null) {
//                fileContents.add(line);
//            }
//            fileBuff.close();
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }

//        if(!fileContents.contains(path)){
        BufferedWriter writer = new BufferedWriter(new FileWriter("out1.txt", true));
        writer.append(text+"\n");
        writer.close();
//        }



    }

    public static void main(String[] args) {
//        File projectDir = new File("/Users/kot0x1/Documents/hackerone/sources/com.zhiliaoapp.musically");
//        File projectDir = new File("/Users/kot0x1/Documents/hackerone/sources/com.leo.appmaster/sources/com/leo/appmaster/sdk/push/p271ui/");
//        File projectDir = new File("/Users/kot0x1/Documents/hackerone/sources/com.cleanmaster.security/sources/com/smgame/");
        String AppsDir = "/Users/kot0x1/Documents/hackerone/sources/";
//        listClasses(projectDir);


//        ArrayList<String> arrlist = new ArrayList<String>();
//        arrlist.add("cn.xender");
//        arrlist.add("com.apps.go.clean.boost.master");
//        arrlist.add("com.apusapps.launcher");
//        arrlist.add("com.azarlive.android");
//        arrlist.add("com.campmobile.snow");
//        arrlist.add("com.cmcm.lite");
//        arrlist.add("com.cmcm.locker");
//        arrlist.add("com.commsource.beautyplus");
//
//
//        arrlist.add("com.contextlogic.wish");
//        arrlist.add("com.cricbuzz.android");
//        arrlist.add("com.cyberlink.youcammakeup");
//        arrlist.add("com.cyberlink.youperfect");
//
//        arrlist.add("com.domobile.applock");
//        arrlist.add("com.dotc.ime.latin.flash");
//        arrlist.add("com.fundevs.app.mediaconverter");
//        arrlist.add("com.ijinshan.kbatterydoctor_en");
//        arrlist.add("com.imdb.mobile");
//        arrlist.add("com.ismaker.android.simsimi");
//        arrlist.add("com.jb.emoji.gokeyboard");
//        arrlist.add("com.jb.gokeyboard");
//        arrlist.add("com.jb.gosms");
//        arrlist.add("com.jio.jioplay.tv");
//        arrlist.add("com.jio.myjio");
//        arrlist.add("com.joeware.android.gpulumera");
//        arrlist.add("com.joom");
//        arrlist.add("com.lazada.android");
//
//        arrlist.add("com.lbe.parallel.intl");
//        arrlist.add("com.linecorp.b612.android");
//        arrlist.add("com.ludashi.dualspace");
//        arrlist.add("com.lyrebirdstudio.collage");
//        arrlist.add("com.lyrebirdstudio.montagenscolagem");
//        arrlist.add("com.melodis.midomiMusicIdentifier.freemium");
//        arrlist.add("com.mobilemotion.dubsmash");
//        arrlist.add("com.nexstreaming.app.kinemasterfree");
//        arrlist.add("com.ogqcorp.bgh");

//        arrlist.add("com.uc.iflow");
//        arrlist.add("com.uc.vmate");
//        arrlist.add("com.telcel.contenedor");
//        arrlist.add("com.studiosol.palcomp3");
//        arrlist.add("com.truecaller");
//        arrlist.add("com.tripadvisor.tripadvisor");
//        arrlist.add("com.rsupport.mvagent");
//        arrlist.add("com.quvideo.xiaoying");
//        arrlist.add("com.tinder");
//        arrlist.add("com.lyft.android.driver");
//        arrlist.add("me.lyft.android");
//        arrlist.add("ru.yandex.yandexnavi");
//        arrlist.add("com.yandex.browser");
//        arrlist.add("com.snapchat.android");
//        arrlist.add("com.xoom.android.app");
//        arrlist.add("com.paypal.android.p2pmobile");
//        arrlist.add("com.my.mail");
//        arrlist.add("com.dropbox.android");
////        arrlist.add("com.shopify.mobile");
//        arrlist.add("com.grabtaxi.driver2");
//        arrlist.add("com.grabtaxi.passenger");
//        arrlist.add("com.grab.food.dax");
//        arrlist.add("com.shopify.pos");
//        arrlist.add("ru.ok.live");
//        arrlist.add("ru.ok.messages");
//        arrlist.add("ru.ok.android");
//        arrlist.add("ru.yandex.yandexmaps");
//        arrlist.add("com.vk.quiz");
//        arrlist.add("com.vk.admin");
//        arrlist.add("com.spotify.s4a");
//        arrlist.add("com.spotify.music");
//        arrlist.add("com.vkontakte.android");
//        arrlist.add("com.venmo");
//        arrlist.add("com.paypal.here");
//        arrlist.add("ru.yandex.mail");
//        arrlist.add("ru.yandex.music");
//        arrlist.add("ru.yandex.metro");
//        arrlist.add("com.pinterest");
//        arrlist.add("ru.mail.calendar");
//        arrlist.add("com.airbnb.android");
//        arrlist.add("ru.mail.mailapp");
//        arrlist.add("com.dropbox.paper");
//        arrlist.add("com.priceline.android.negotiator");

//        arrlist.add("io.faceapp");
//        arrlist.add("in.startv.hotstar");
//        arrlist.add("flipboard.app");
//        arrlist.add("com.zentertain.photoeditor");
//        arrlist.add("com.zentertain.photocollage");
//        arrlist.add("com.xvideostudio.videoeditor");
//        arrlist.add("com.surpax.ledflashlight.panel");
//        arrlist.add("com.stupeflix.replay");
//        arrlist.add("com.studiosol.palcomp3");
//        arrlist.add("com.sirma.mobile.bible.android");
//        arrlist.add("com.sgiggle.production");
//        arrlist.add("com.glu.deerhunt2");
//        arrlist.add("com.kabam.marvelbattle");

//        arrlist.add("air.com.hypah.io.slither");
//        arrlist.add("all.video.downloader.allvideodownloader");
//        arrlist.add("app.buzz.share");
//        arrlist.add("at.ner.lepsWorld2");
//        arrlist.add("bubbleshooter.orig");
//        arrlist.add("cn.wps.moffice_eng");
//        arrlist.add("cn.xender");
//        arrlist.add("com.adobe.psmobile");
//        arrlist.add("com.adobe.reader");
//        arrlist.add("com.aim.racing");
//        arrlist.add("com.alibaba.aliexpresshd");
//        arrlist.add("com.amazon.avod.thirdpartyclient");
//        arrlist.add("com.amazon.kindle");
//        arrlist.add("com.amazon.mp3");
//        arrlist.add("com.amazon.mShop.android.shopping");
//        arrlist.add("com.android.chrome");
//        arrlist.add("com.ansangha.drdriving");
//        arrlist.add("com.antivirus");
//        arrlist.add("com.app.downloadmanager");
//        arrlist.add("com.apps.go.clean.boost.master");

//        arrlist.add("com.appsomniacs.da2");
//        arrlist.add("com.appstar.callrecorder");
//        arrlist.add("com.apusapps.launcher");
//        arrlist.add("com.asus.filemanager");
//        arrlist.add("com.audible.application");
//        arrlist.add("com.avast.android.mobilesecurity");
//        arrlist.add("com.azarlive.android");
//        arrlist.add("com.badoo.mobile");
//        arrlist.add("com.bbm");
//        arrlist.add("com.bestcoolfungames.antsmasher");
//        arrlist.add("com.bigduckgames.flow");
//        arrlist.add("com.billiards.city.pool.nation.club");
//        arrlist.add("com.bitmango.rolltheballunrollme");
//        arrlist.add("com.bitstrips.imoji");
//        arrlist.add("com.booking");
//        arrlist.add("com.bsb.hike");
//        arrlist.add("com.cam001.selfie");
//        arrlist.add("com.camerasideas.instashot");
//        arrlist.add("com.campmobile.snow");
//        arrlist.add("com.cleanmaster.mguard");
//
//
//        arrlist.add("com.cleanmaster.security");
//        arrlist.add("com.cmcm.lite");
//        arrlist.add("com.cmcm.locker");
//        arrlist.add("com.cmplay.tiles2");
//        arrlist.add("com.colorup.game");
//        arrlist.add("com.combineinc.streetracing.driftthreeD");
//        arrlist.add("com.commsource.beautyplus");
//        arrlist.add("com.contextlogic.wish");
//        arrlist.add("com.creativemobile.DragRacing");
//        arrlist.add("com.cricbuzz.android");
//        arrlist.add("com.cyberlink.youcammakeup");
//        arrlist.add("com.cyberlink.youperfect");
//        arrlist.add("com.cyworld.camera");
//        arrlist.add("com.devuni.flashlight");
//        arrlist.add("com.differencetenderwhite.skirt");
//        arrlist.add("com.digidust.elokence.akinator.freemium");
//        arrlist.add("com.disney.wheresmywater2_goo");
//        arrlist.add("com.domobile.applock");
//        arrlist.add("com.dotc.ime.latin.flash");
//        arrlist.add("com.dropbox.android");


//        arrlist.add("com.drweb");
//        arrlist.add("com.dsi.ant.plugins.antplus");
//        arrlist.add("com.dsi.ant.service.socket");
//        arrlist.add("com.dts.freefireth");
//        arrlist.add("com.duolingo");
//        arrlist.add("com.dvloper.granny");
//        arrlist.add("com.ea.game.pvz2_row");
//        arrlist.add("com.ea.game.pvzfree_row");
//        arrlist.add("com.ea.game.simpsons4_row");
//        arrlist.add("com.ea.games.r3_row");
//        arrlist.add("com.ea.games.simsfreeplay_row");
//        arrlist.add("com.ea.gp.fifamobile");
//        arrlist.add("com.ebay.mobile");
//        arrlist.add("com.emoji.coolkeyboard");
//        arrlist.add("com.etermax.preguntados.lite");
//        arrlist.add("com.eterno");
//        arrlist.add("com.evernote");
//        arrlist.add("com.explorationbase.ExplorationLite");
//        arrlist.add("com.facebook.katana");
//        arrlist.add("com.facebook.lite");
//        arrlist.add("net.one97.paytm");
//
//
//
//        for (int counter = 0; counter < arrlist.size(); counter++) {
//            String id_app = arrlist.get(counter);
//            String AppDir = AppsDir+id_app+"/";
//            File projectDir = new File(AppDir);
//            listClasses(projectDir, id_app);
//        }
        File file = new File(AppsDir);
        String[] directories = file.list(new FilenameFilter(){

            @Override
            public boolean accept(File current, String name) {
                return new File(current, name).isDirectory();
            }
        });
        ArrayList<String> arrlist =  new ArrayList<String>(Arrays.asList(directories));
//        System.out.println(arrlist);




        for (int counter = 0; counter < arrlist.size(); counter++) {
            String id_app = arrlist.get(counter);
            String AppDir = AppsDir+id_app+"/";
            File projectDir = new File(AppDir);
            listClasses(projectDir, id_app);
        }

    }
}

