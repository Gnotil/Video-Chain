package cn.edu.evidence.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VideoEvidence {
    private Long id;
    private String cid;
    private VideoData data;
    private List<VideoData> subDataList;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class VideoData {
        private String hash;
        private String cid;
        private String addr;
        private Long timestamp;
    }
}
