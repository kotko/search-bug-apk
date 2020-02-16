package me.kotko.searchbugapk.searchscripts;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.body.CallableDeclaration;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.ConstructorDeclaration;
import com.github.javaparser.ast.body.FieldDeclaration;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.stmt.ExpressionStmt;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import com.github.javaparser.utils.ClassUtils;
import me.kotko.searchbugapk.support.DirExplorer;
import me.kotko.searchbugapk.support.SaveReportBug;
import me.kotko.searchbugapk.support.SearchInNextLevel;
import me.kotko.searchbugapk.support.WorkActivity;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SearchBroadcastBug {
    Boolean parentSearch = false;
    ArrayList<String> CallMethods = new ArrayList<String>();
    ArrayList<String> excludeFields = new ArrayList<String>();
//    String excludeFields;
    ArrayList<String> NextLevelList = new ArrayList<String>();

    public String MD5(String md5) {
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


    public void SetOptionsSearch(){
        excludeFields.add("android.intent.action.INSTALL_PACKAGE");
        excludeFields.add("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
        excludeFields.add("android.support.BIND_NOTIFICATION_SIDE_CHANNEL");
        excludeFields.add("android.settings.AIRPLANE_MODE_SETTINGS");
        excludeFields.add("android.intent.action.VIEW");
        excludeFields.add("android.intent.action.SEND");
        excludeFields.add("android.settings.INPUT_METHOD_SETTINGS");
        excludeFields.add("android.intent.action.EDIT");
        excludeFields.add("android.settings.WIFI_SETTINGS");
        excludeFields.add("android.settings.APP_NOTIFICATION_SETTINGS");
        excludeFields.add("com.android.launcher.action.INSTALL_SHORTCUT");
        excludeFields.add("com.android.launcher.action.UNINSTALL_SHORTCUT");
        excludeFields.add("android.intent.action.MAIN");
        excludeFields.add("android.media.action.IMAGE_CAPTURE");
        excludeFields.add("android.speech.action.WEB_SEARCH");
        excludeFields.add("android.settings.APPLICATION_DETAILS_SETTINGS");
        excludeFields.add("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
        excludeFields.add("android.intent.action.DIAL");
        excludeFields.add("android.settings.LOCATION_SOURCE_SETTINGS");
        excludeFields.add("android.intent.action.MEDIA_BUTTON");
        excludeFields.add("com.google.firebase.MESSAGING_EVENT");
        excludeFields.add("com.google.android.c2dm.intent.REGISTER");
        excludeFields.add("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        excludeFields.add("android.intent.action.SENDTO");
        excludeFields.add("android.intent.action.GET_CONTENT");
        excludeFields.add("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        excludeFields.add("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        excludeFields.add("android.intent.action.PICK");
        excludeFields.add("android.intent.action.INSERT");
        excludeFields.add("android.intent.action.PROXY_CHANGE");
        excludeFields.add("android.settings.LOCALE_SETTINGS");
        excludeFields.add("UPDATE_METADATA");
        excludeFields.add("android.settings.USAGE_ACCESS_SETTINGS");
        excludeFields.add("android.media.MediaRouteProviderService");
        excludeFields.add("android.settings.INTERNAL_STORAGE_SETTINGS");
        excludeFields.add("android.support.customtabs.action.CustomTabsService");
        excludeFields.add("android.settings.SECURITY_SETTINGS");
        excludeFields.add("android.intent.action.DELETE");
        excludeFields.add("UPDATE_VIEW_INFO");
        excludeFields.add("com.google.iid.TOKEN_REQUEST");
        excludeFields.add("com.google.firebase.iid.TOKEN_REFRESH");
        excludeFields.add("android.settings.MANAGE_APPLICATIONS_SETTINGS");
        excludeFields.add("com.android.vending.INSTALL_REFERRER");
        excludeFields.add("android.intent.action.SEARCH");
        excludeFields.add("android.google.analytics.action.DEEPLINK_ACTION");
        excludeFields.add("com.google.android.gms.auth.api.credentials.PICKER");
        excludeFields.add("android.settings.SETTINGS");
        excludeFields.add("android.settings.DATA_ROAMING_SETTINGS");
        excludeFields.add("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        excludeFields.add("android.intent.action.OPEN_DOCUMENT_TREE");
        excludeFields.add("android.intent.action.ACTION_SHUTDOWN");
        excludeFields.add("android.settings.ACCESSIBILITY_SETTINGS");
        excludeFields.add("com.android.vending.billing.InAppBillingService.BIND");
        excludeFields.add("android.speech.action.RECOGNIZE_SPEECH");
        excludeFields.add("android.settings.ACTION_PRINT_SETTINGS");
        excludeFields.add("android.appwidget.action.APPWIDGET_BIND");
        excludeFields.add("android.settings.DATE_SETTINGS");
        excludeFields.add("com.facebook.platform.PLATFORM_SERVICE");
        excludeFields.add("com.google.firebase.messaging.NOTIFICATION_DISMISS");
        excludeFields.add("com.google.firebase.messaging.NOTIFICATION_OPEN");
        excludeFields.add("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        excludeFields.add("android.intent.action.CREATE_SHORTCUT");
        excludeFields.add("android.media.action.VIDEO_CAPTURE");
        excludeFields.add("com.google.firebase.auth.api.gms.ui.START_WEB_SIGN_IN");
//        this.excludeFields = "android\\.intent\\.extra\\.REFERRER_NAME|android\\.intent\\.extra\\.REFERRER|android:support:fragments|FRAGMENTS_TAG|KEY_ON_READ";
    }

    public SearchBroadcastBug(File projectDir, String id_app, ArrayList ActivityList){
        SetOptionsSearch();

        File searchDir = projectDir;

//        List<String> myList = new ArrayList<String>(Arrays.asList(id_app.split("\\.")));
//        String firstFolder = myList.get(0);
//        searchDir = new File(projectDir.getPath()+"/sources/"+firstFolder+"/");

        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {
            try {
//                if(ActivityList.contains(path)) {

                    try {
                        new VoidVisitorAdapter<Object>() {
                            @Override
                            public void visit(ObjectCreationExpr n, Object arg) {
                                super.visit(n, arg);
                                Pattern p = Pattern.compile(".*new Intent\\(\"(.*)\"\\)");
                                Matcher m = p.matcher(n.toString());
                                if(m.find()){
                                   String Action = m.group(1);
//                                   System.out.println(Action);
                                   if(!excludeFields.contains(Action) && !Action.matches(".*com\\.huawei\\.android.*") && !Action.matches(".*appmonet-broadcast.*") && !Action.matches(".*com\\.appboy.*") && !Action.matches(".*com\\.facebook.*") && !Action.matches(".*com\\.google\\.firebase.*") && !Action.matches(".*android\\.intent\\.action\\.(DIAL|MAIN|GET_CONTENT|INSERT|VIEW|PICK|SEND|EDIT).*") && !Action.matches(".*com\\.google\\.android.*")){
                                        WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                        String CurrentActivity = WorkActivity.GetCurrentActivity();
                                        String CurrentActivityName = WorkActivity.GetCurrentActivityName();


                                        String text1 = MD5(Action.toString());
                                        String ParentActivity = "";
                                        String text = path+" >>> "+"<b>new Intent is:</b> <span style=\"user-select: all;\" class=\"text-danger\">"+Action+"</span>";
                                        if (!SaveReportBug.existInFile(text1)) {
                                            try {
                                                new SaveReportBug(text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
                                            } catch (IOException e) {
//                                                e.printStackTrace();
                                            }
                                        }
                                   }
                                }
                            }
                        }.visit(StaticJavaParser.parse(file), null);
                    } catch (ClassCastException | StackOverflowError | ParseProblemException | IndexOutOfBoundsException | IOException e) {
//                        e.printStackTrace();

                    }


//                    try {
//                        new VoidVisitorAdapter<Object>() {
//                            @Override
//                            public void visit(MethodCallExpr n, Object arg) {
//                                super.visit(n, arg);
////                                System.out.println(n);
//                                Pattern p = Pattern.compile(".*setAction\\(\"(.*)\"\\)");
//                                Matcher m = p.matcher(n.toString());
//                                if(m.find()){
//                                    String Action = m.group(1);
//                                    if(!excludeFields.contains(Action)) {
//                                        WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
//                                        String CurrentActivity = WorkActivity.GetCurrentActivity();
//                                        String CurrentActivityName = WorkActivity.GetCurrentActivityName();
//
//                                        String ParentActivity = "";
//                                        String text = path + " >>> " + "<b>setAction is:</b> <span style=\"user-select: all;\" class=\"text-danger\">"+Action+"</span>";
//                                        if ((WorkActivity.CheckExported() || NextLevelList.contains(path)) && !SaveReportBug.existInFile(text)) {
//                                            try {
//                                                SaveReportBug.Save(text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
//                                            } catch (IOException e) {
////                                                e.printStackTrace();
//                                            }
//                                        }
//                                    }
//                                }
//                            }
//                        }.visit(StaticJavaParser.parse(file), null);
//                    } catch (ClassCastException |  StackOverflowError |  ParseProblemException | IndexOutOfBoundsException | IOException e) {
////                        e.printStackTrace();
//
//                    }



//                }
            }catch (NullPointerException e){

            }

        }).explore(searchDir);
    }
}
