package cn.edu.evidence.api;

import cn.edu.core.base.Result;
import cn.edu.core.utils.Constants;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(value = "service-evidence", contextId = "IPFSClient")
public interface IPFSClient {

    String API = Constants.API + "/ipfs";

    @PostMapping(API + "/upload")
    Result<String> upload(@RequestParam("content") String content);

    @GetMapping(API + "/download/{cid}")
    Result<String> download(@PathVariable("cid") String cid);
}
