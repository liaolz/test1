package com.llz.demo15IO;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class test173 {
    public static void main(String[] args) throws IOException {
        //网络爬取

        //获取姓氏：https://hanyu.baidu.com/shici/detail?pid=0b2f266d4c0ddb3ee693fdb1137ee1b0d&ffrom=kg0
        //男生名字：http://www.haoming8.cn/baobao/10881.html
        //女生姓名：http://www.haoming8.cn/baobao/7641.html

        //1.定义变量表示网址
        String familyNameNet = "https://hanyu.baidu.com/shici/detail?pid=0b2f266d4c0ddb3ee693fdb1137ee1b0d&ffrom=kg0";
        String boyNameNet = "http://www.haoming8.cn/baobao/10881.html";
        String girlNameNet = "http://www.haoming8.cn/baobao/7641.html";

        //2.爬取数据，把网址上的数据拼接成字符串
        String familyNameStr = webCrawler(familyNameNet);
        String boyNameStr = webCrawler(boyNameNet);
        String girlNameStr = webCrawler(girlNameNet);

        //3.通过正则表达式，把符合要求的数据获取出来
        ArrayList<String> familyNameTempList = getData(familyNameStr, "(.{4})(，|。)", 1);
        ArrayList<String> boyNameTempList = getData(boyNameStr, "([\\u4E00-\\u9FA5]{2})(、|。)", 1);
        ArrayList<String> girlNameTempList = getData(girlNameStr, "(.. ){4}..", 0);//0表示完整数据

        //4.处理数据
        //姓氏：把每一个姓氏拆开并添加到新的集合中
        ArrayList<String> familyNameList = new ArrayList<>();
        for (String str : familyNameTempList) {
            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                familyNameList.add(ch + "");
            }
        }
        //男生的名字：去重
        ArrayList<String> boyNameList = new ArrayList<>();
        for (String str : boyNameTempList) {
            if (!(boyNameList.contains(str))) {
                boyNameList.add(str);
            }
        }
        //女生的名字：把里面的每一个数据按空格分割
        ArrayList<String> girlNameList = new ArrayList<>();
        for (String str : girlNameTempList) {
            String[] s = str.split(" ");
            for (int i = 0; i < s.length; i++) {
                girlNameList.add(s[i]);
            }
        }

        //5.随机拼接，得到最终名字
        //姓名（唯一）-性别-年龄
        ArrayList<String> list = getInfos(familyNameList, boyNameList, girlNameList, 25, 6);
        Collections.shuffle(list);
        //System.out.println(list);

        //6.写出数据
        BufferedWriter bw = new BufferedWriter(new FileWriter(""));
        for (String s : list) {
            bw.write(s);
            bw.newLine();
        }
        bw.close();


    }

//    private static ArrayList<String> getData(String str, String regex, int index) {
//        ArrayList<String> list=new ArrayList<>();
//        Pattern p = Pattern.compile(regex);
//        Matcher matcher = p.matcher(str);
//        while(matcher.find()) {
//            list.add(matcher.group(index));
//        }
//        return list;
//    }
//
//    private static String webCrawler(String net) throws IOException {
//        StringBuilder sb = new StringBuilder();
//        URL url=new URL(net);
//        URLConnection conn = url.openConnection();
//        InputStreamReader isr = new InputStreamReader(conn.getInputStream());
//        int ch;
//        while((ch=isr.read())!=-1){
//            sb.append((char)ch);
//        }
//        return sb.toString();
//    }


    //根据正则表达式获取想要的数据
    //参数一：所有的数据  参数二：正则表达式  参数三：表示获取符合要求的数据的第几组
    private static ArrayList<String> getData(String str, String regex, int index) {
        //1.创建集合存放数据
        ArrayList<String> list = new ArrayList<>();
        //2.按照正则表达式的规则获取数据
        //按照pattern正则表达式对象的规则，从str中找数据
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            list.add(matcher.group(index));
        }
        return list;
    }

    //爬取数据，拼接成字符串
    //形参：网址   返回值：拼接子后的所有数据
    public static String webCrawler(String net) throws IOException {
        //1.定义StringBuilder拼接爬取到的数据
        StringBuilder sb = new StringBuilder();
        //2.创建一个URL对象，表示网址
        URL url = new URL(net);
        //3.连接上这个网址
        //细节：保证网络畅通，网址可连接
        URLConnection conn = url.openConnection();
        //4.读取数据
        InputStreamReader isr = new InputStreamReader(conn.getInputStream());
        int ch;
        while ((ch = isr.read()) != -1) {
            sb.append((char) ch);
        }
        //释放资源
        isr.close();
        //返回数据
        return sb.toString();
    }

    //获取男生和女生的信息：张三-男-23
    //参数一二三：表示每一个名字库
    //参数四：男生的个数   参数五：女生的个数
    public static ArrayList<String> getInfos(ArrayList<String> familyNameList, ArrayList<String> boyNameList, ArrayList<String> girlNameList, int boyCount, int girlCount) {
        //1.生成男生不重复的名字
        HashSet<String> boyhs = new HashSet<>();
        while (true) {
            if (boyhs.size() == boyCount) {
                break;
            }
            Collections.shuffle(familyNameList);
            Collections.shuffle(boyNameList);
            boyhs.add(familyNameList.get(0) + boyNameList.get(0));
        }

        //2.生成女生不重复的名字
        HashSet<String> girlhs = new HashSet<>();
        while (true) {
            if (girlhs.size() == girlCount) {
                break;
            }
            Collections.shuffle(familyNameList);
            Collections.shuffle(girlNameList);
            girlhs.add(familyNameList.get(0) + girlNameList.get(0));
        }

        //3.把所有名字按指定格式输出
        ArrayList<String> list = new ArrayList<>();
        Random r = new Random();
        //男生：18~27
        for (String boyName : boyhs) {
            int index = r.nextInt(10) + 18;
            list.add(boyName + "-男-" + index);
        }
        //女生:18~25
        for (String girlName : girlhs) {
            int index = r.nextInt(8) + 18;
            list.add(girlName + "-女-" + index);
        }
        return list;

    }
}
