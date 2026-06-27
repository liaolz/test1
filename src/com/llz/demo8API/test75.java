package com.llz.demo8API;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class test75 {
    public static void main(String[] args) throws ParseException {
        String startStr = "2023年11月11日 0:0:0";
        String endStr = "2023年11月11日 0:10:0";
        //先获取开始时间和终止时间
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        Date startDate = sdf.parse(startStr);
        Date endDate = sdf.parse(endStr);
        long startTime = startDate.getTime();
        long endTime = endDate.getTime();

        //获取下单时间
        String orderStr1 = "2023年11月11日 0:01:00";
        String orderStr2 = "2023年11月11日 0:11:0";
        Date orderDate1 = sdf.parse(orderStr1);
        Date orderDate2 = sdf.parse(orderStr2);
        long orderTime1 = orderDate1.getTime();
        long orderTime2 = orderDate2.getTime();

        //比较
        if (orderTime1 >= startTime && orderTime1 <= endTime) {
            System.out.println("第一位同学参加上了秒杀活动");
        } else {
            System.out.println("第一位同学没有参见上秒杀活动");
        }

        if (orderTime2 >= startTime && orderTime2 <= endTime) {
            System.out.println("第位二同学参加上了秒杀活动");
        } else {
            System.out.println("第二位同学没有参见上秒杀活动");
        }

    }
}
