package org.demo.util;

import java.security.MessageDigest;

public class demo {
    public static void main(String[] args) {

        String md5Password = getMD5Password(getMD5Password(getMD5Password("11" + "11")+"11")+"11");
        System.out.println(md5Password);

    }

    public final static String getMD5Password(final String password) {
        char[] hexDigits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9',
                'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            byte[] strTemp = password.getBytes();
            MessageDigest mdTemp = MessageDigest.getInstance("MD5");
            mdTemp.update(strTemp);
            byte[] md = mdTemp.digest();
            int j = md.length;
            char[] str = new char[j * 2];
            int k = 0;
            for (int i = 0; i < j; i++) {
                byte byte0 = md[i];
                str[k++] = hexDigits[byte0 >>> 4 & 0xf];
                str[k++] = hexDigits[byte0 & 0xf];
            }
            return new String(str);
        } catch (Exception e) {
//            logger.info("User " + password + " MD5 password make error. message is: " + e);
            return null;
        }
    }


}
