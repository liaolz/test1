package com.llz.demo8API;

import java.util.Calendar;
import java.util.Date;

public class test76 {
    public static void main(String[] args) {
        //Calendar类:单独修改时间的年月日，抽象类

        //会根据不同时区来返回不同的日历对象
        //会把时间中的纪元、年、月、日、时、分、秒、星期放到一个数组中
        //如果获取月份：范围是0~11，如果获取到的是0，实际就是1月
        //星期：1（星期日） 2（星期一） 3（星期二） 4 5 6 7（星期六）
        //数组： 0索引对应 纪元
        //1：年
        //2：月   3：一年中的第几周  4：一个月中的第几周   5：一个月的第几天（日期）
        //...16
        Calendar c = Calendar.getInstance();
        System.out.println(c);

        //修改日历代表的时间
        Date d = new Date(0L);
        c.setTime(d);
        System.out.println(c);

        //c.setTimeInMillis(1000L);

        System.out.println(c.getTime());

        c.set(Calendar.YEAR, 2000);
        c.set(Calendar.MONTH,11); //加入超过11，就会相应的增加年份，继续增
        c.set(Calendar.DAY_OF_MONTH,10);
        //调用方法在这个基础上增加一个月
        c.add(Calendar.MONTH,-1);


        //在calendar类中，把索引对应的数字定义成了常量
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH)+1;
        int day = c.get(Calendar.DAY_OF_MONTH);
        int week=c.get(Calendar.DAY_OF_WEEK);
        System.out.println(year+","+month+","+day+","+getWeek(week));


    }


    //查表法
    //把数据用表装起来         让数据和索引产生对应关系
    //传入对应的数字：1~7
    //返回对应的星期
    public static String getWeek(int week){
        //定义数组，让汉字与星期几对应
        String[] arr={"","星期日","星期一","星期二","星期三","星期四","星期五","星期六"};
        return arr[week];
    }
}
