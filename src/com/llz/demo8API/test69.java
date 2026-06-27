package com.llz.demo8API;

public class test69 {
    public static void main(String[] args) {
       /* String regex1="1[3-9]\\d{9}";
        System.out.println("13112345678".matches(regex1));

        System.out.println(".".matches("\\."));     // \去掉。原本意义，\.表示点

        String regex2="\\w+@[\\w&&[^_]]{2,6}(\\.[a-zA-z]{2,3}){1,2}";
        System.out.println("dlei0009@pci.com.cn".matches(regex2));
        System.out.println("1234675@qq.com".matches(regex2));
        */

        String userNameRegex="\\w{4,16}";
        System.out.println("zhangsan".matches(userNameRegex));

        String idRegex1="[1-9]\\d{16}(\\d|X|x)";
        String idRegex2="[1-9]\\d{5}[\\dXx]";

        //忽略大小写
        String regex1="(?i)abc";     //abc大小写都忽略
        String regex2="a(?i)bc";     //只忽略bc
        String regex3="a((?i)b)c";   //只忽略b
        System.out.println("ABC".matches(regex1));//true
        System.out.println("Abc".matches(regex2));//false
        System.out.println("aBc".matches(regex3));//true

        String IdRegex1="[1-9]\\d{5}(18|19|20)\\d{2}(0[1-9]|1[0-2])(0[1-9]|1\\d|2\\d|3[0-1])\\d{3}(\\d|(?i)x)";
    }
}
