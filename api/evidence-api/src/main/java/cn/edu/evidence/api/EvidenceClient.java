package cn.edu.evidence.api;

import cn.edu.core.base.Result;
import cn.edu.core.utils.Constants;
import cn.edu.evidence.pojo.KeyModel;
import cn.edu.evidence.pojo.VideoEvidence;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(value = "service-evidence", contextId = "EvidenceClient")
public interface EvidenceClient {

    String API = Constants.API + "/evidence";

    @GetMapping(API + "/genKey")
    Result<KeyModel> genKey();

    @PostMapping(API + "/createVideo")
    Result<String> createVideo(@RequestParam("videoId") Long videoId,
                               @RequestParam("cid") String cid);

    @PostMapping(API + "/setVideoData")
    Result<String> setVideoData(@RequestParam("videoId") Long videoId,
                                @RequestParam("hash") String hash,
                                @RequestParam("cid") String cid);

    @PostMapping(API + "/addVideoSubData")
    Result<String> addVideoSubData(@RequestParam("videoId") Long videoId,
                                   @RequestParam("hash") String hash,
                                   @RequestParam("cid") String cid);

    @GetMapping(API + "/getVideo")
    Result<VideoEvidence> getVideo(@RequestParam("videoId") Long videoId);
}
