package cn.edu.video.components.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class Location {
    private String address; // 详细地址信息
    private Content content; // 结构信息
    private Integer status; // 结果状态返回码
    private String message; // 结果状态信息

    public static Location localhost() {
        Location location = new Location();
        location.setContent(new Content("本地测试", null, new Content.Point("*", "*")));
        return location;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Content {
        private String address; // 简要地址信息
        private AddressDetail address_detail; // 结构化地址信息
        private Point point; // 当前城市中心点

        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        public static class AddressDetail {
            private String city; // 城市
            private Integer city_code; // 城市代码
            private String province; // 省份
        }

        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        public static class Point {
            private String x; // 当前城市中心点经度
            private String y; // 当前城市中心点纬度
        }
    }
}
