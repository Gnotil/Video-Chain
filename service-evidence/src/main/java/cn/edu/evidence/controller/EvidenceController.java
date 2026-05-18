package cn.edu.evidence.controller;

import cn.edu.admin.api.AdminClient;
import cn.edu.core.base.Result;
import cn.edu.core.utils.Constants;
import cn.edu.evidence.config.ContractConfig;
import cn.edu.evidence.pojo.KeyModel;
import cn.edu.evidence.pojo.VideoEvidence;
import cn.edu.evidence.service.VideoService;
import cn.edu.web.util.JwtUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.fisco.bcos.sdk.client.Client;
import org.fisco.bcos.sdk.crypto.CryptoSuite;
import org.fisco.bcos.sdk.crypto.keypair.CryptoKeyPair;
import org.springframework.web.bind.annotation.*;

@Slf4j
@Api(tags = "【存证服务】")
@RestController
@RequestMapping(Constants.API + "/evidence")
@AllArgsConstructor
public class EvidenceController {

    private final AdminClient adminClient;
    private final Client client;
    private final ContractConfig config;
    private final CryptoSuite cryptoSuite;
    private final VideoService videoService;

    @ApiOperation("生成区块链密钥")
    @GetMapping("/genKey")
    public Result<KeyModel> genKey() {
        CryptoKeyPair keyPair = cryptoSuite.createKeyPair();
        return Result.success(new KeyModel(keyPair.getAddress(), keyPair.getHexPrivateKey(), keyPair.getHexPublicKey()));
    }

    @ApiOperation("创建视频")
    @PostMapping("/createVideo")
    public Result<String> createVideo(@RequestParam("videoId") Long videoId,
                                      @RequestParam("cid") String cid) {
        String txId = getVideoService().createVideo(videoId, cid).getTransactionHash();
        return Result.success(txId);
    }

    @ApiOperation("设置视频属性")
    @PostMapping("/setVideoData")
    public Result<String> setVideoData(@RequestParam("videoId") Long videoId,
                                       @RequestParam("hash") String hash,
                                       @RequestParam("cid") String cid) {
        String txId = getVideoService().setVideoData(videoId, hash, cid).getTransactionHash();
        return Result.success(txId);
    }

    @ApiOperation("添加视频子属性")
    @PostMapping("/addVideoSubData")
    public Result<String> addVideoSubData(@RequestParam("videoId") Long videoId,
                                          @RequestParam("hash") String hash,
                                          @RequestParam("cid") String cid) {
        String txId = getVideoService().addVideoSubData(videoId, hash, cid).getTransactionHash();
        return Result.success(txId);
    }

    @ApiOperation("获取视频信息")
    @GetMapping("/getVideo")
    public Result<VideoEvidence> getVideo(@RequestParam("videoId") Long videoId) {
        VideoEvidence video = videoService.getVideo(videoId);
        return Result.success(video);
    }

    private VideoService getVideoService() {
        String secret = adminClient.getSecretById(JwtUtils.getUserId()).getData();
        CryptoKeyPair cryptoKeyPair = cryptoSuite.createKeyPair(secret);
        return new VideoService(client, cryptoKeyPair, config.getEvidenceAddress());
    }
}
