package com.llz.demo5String;

public class test40 {
    public static void main(String[] args) {
        //敏感词替换
        //String replace(旧值,新值) 注意：返回替换后的值
        String talk="你玩的真好，以后不要再玩了，TMD,CNM";
        //定义一个敏感词库
        String[] arr={"TMD","CNM","SB","MLGB"};
        //循环的到数组中的每一个敏感词，依次替换
        for (int i = 0; i < arr.length; i++) {
            talk=talk.replace(arr[i],"***");
        }
        //替换
      //  String result =talk.replace("TMD","***");
        //打印
        System.out.println(talk);
    }
}
