package cn.edu.video.facade;

import cn.edu.evidence.api.EvidenceClient;
import cn.edu.evidence.api.IPFSClient;
import cn.edu.video.utils.GMUtils;
import com.alibaba.fastjson.JSONObject;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@Transactional
@AllArgsConstructor
public class EvidenceFacade {

    private final EvidenceClient evidenceClient;
    private final IPFSClient ipfsClient;

    public String setVideoData(Long id, String content) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("content", content);
        String jsonStr = jsonObject.toJSONString();
        String hash = GMUtils.calcHash(jsonStr);
        String cid = ipfsClient.upload(jsonStr).getData();
        String txId = evidenceClient.setVideoData(id, hash, cid).getData();
        log.info("setVideoData：{} => {}", jsonStr, txId);
        return txId;
    }

    public String addVideoSubData(Long id, String name, String content) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", name);
        jsonObject.put("content", content);
        String jsonStr = jsonObject.toJSONString();
        String hash = GMUtils.calcHash(jsonStr);
        String cid = ipfsClient.upload(jsonStr).getData();
        String txId = evidenceClient.addVideoSubData(id, hash, cid).getData();
        log.info("evidenceClient：{} => {}", jsonStr, txId);
        return txId;
    }
}
