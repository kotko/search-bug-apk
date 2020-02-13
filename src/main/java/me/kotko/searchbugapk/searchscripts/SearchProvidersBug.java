package me.kotko.searchbugapk.searchscripts;

import me.kotko.searchbugapk.support.SaveProvidersBug;
import me.kotko.searchbugapk.support.SaveReportBug;
import me.kotko.searchbugapk.support.WorkActivity;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class SearchProvidersBug {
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
    public SearchProvidersBug(File projectDir, String id_app, ArrayList ActivityList) {

//        String textCheck =
        if(!ActivityList.isEmpty()){
            String text = "<ul>";

            String text1 = MD5(text.join("\n", ActivityList));

            for (int counter = 0; counter < ActivityList.size(); counter++){
                text += "<li>"+ActivityList.get(counter)+"</li>";
            }
            text += "</ul>";
            if (!SaveProvidersBug.existInFile(text1)) {
                try {
                    new SaveProvidersBug(text1, text, "", "path", id_app, "", "");
                } catch (IOException e) {
//                e.printStackTrace();
                }
            }
        }

    }
}
