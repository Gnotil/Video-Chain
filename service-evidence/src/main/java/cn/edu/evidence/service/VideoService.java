package cn.edu.evidence.service;

import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Status;
import cn.edu.evidence.pojo.VideoEvidence;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.fisco.bcos.sdk.abi.datatypes.generated.tuples.generated.Tuple4;
import org.fisco.bcos.sdk.abi.datatypes.generated.tuples.generated.Tuple5;
import org.fisco.bcos.sdk.client.Client;
import org.fisco.bcos.sdk.crypto.keypair.CryptoKeyPair;
import org.fisco.bcos.sdk.model.TransactionReceipt;
import org.fisco.bcos.sdk.transaction.model.exception.ContractException;
import org.fisco.bcos.sdk.utils.Numeric;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

// 交易回执状态 https://fisco-bcos-documentation.readthedocs.io/zh_CN/latest/docs/api.html

@Slf4j
public class VideoService {

    private final VideoFactory videoFactory;

    public VideoService(Client client, CryptoKeyPair credential, String address) {
        this.videoFactory = new VideoFactory(address, client, credential);
    }

    public TransactionReceipt createVideo(Long videoId, String cid) {
        TransactionReceipt receipt = videoFactory.createVideo(BigInteger.valueOf(videoId), cid);
        log.info(JSON.toJSONString(receipt));
        if (!receipt.isStatusOK()) {
            throw new GlobalException(Status.FISCO_ERROR.getCode(), receipt.getStatusMsg());
        }
        return receipt;
    }

    public TransactionReceipt setVideoData(Long videoId, String hash, String cid) {
        byte[] _hash = Numeric.hexStringToByteArray(hash);
        TransactionReceipt receipt = videoFactory.setVideoData(BigInteger.valueOf(videoId), _hash, cid);
        log.info(JSON.toJSONString(receipt));
        if (!receipt.isStatusOK()) {
            throw new GlobalException(Status.FISCO_ERROR.getCode(), receipt.getStatusMsg());
        }
        return receipt;
    }

    public TransactionReceipt addVideoSubData(Long videoId, String hash, String cid) {
        byte[] _hash = Numeric.hexStringToByteArray(hash);
        TransactionReceipt receipt = videoFactory.addVideoSubData(BigInteger.valueOf(videoId), _hash, cid);
        log.info(JSON.toJSONString(receipt));
        if (!receipt.isStatusOK()) {
            throw new GlobalException(Status.FISCO_ERROR.getCode(), receipt.getStatusMsg());
        }
        return receipt;
    }

    public VideoEvidence getVideo(Long videoId) {
        try {
            BigInteger _videoId = BigInteger.valueOf(videoId);
            String cid = videoFactory.getVideo(_videoId);
            Tuple4<byte[], String, String, BigInteger> tuple2 = videoFactory.getVideoData(_videoId);
            Tuple5<BigInteger, List<byte[]>, List<String>, List<String>, List<BigInteger>> tuple3 = videoFactory.getVideoSubData(_videoId);

            String dataHash = Numeric.toHexStringNoPrefix(tuple2.getValue1());
            String dataCid = tuple2.getValue2();
            String dataAddr = tuple2.getValue3();
            Long dataTimestamp = tuple2.getValue4().longValue();
            VideoEvidence.VideoData data = new VideoEvidence.VideoData(dataHash, dataCid, dataAddr, dataTimestamp);

            int dataLen = tuple3.getValue1().intValue();
            List<VideoEvidence.VideoData> subDataList = new ArrayList<>(dataLen);
            for (int i = 0; i < dataLen; i++) {
                String subDataHash = Numeric.toHexStringNoPrefix(tuple3.getValue2().get(i));
                String subDataCid = tuple3.getValue3().get(i);
                String subDataAddr = tuple3.getValue4().get(i);
                Long subDataTimestamp = tuple3.getValue5().get(i).longValue();
                subDataList.add(new VideoEvidence.VideoData(subDataHash, subDataCid, subDataAddr, subDataTimestamp));
            }
            return new VideoEvidence(videoId, cid, data, subDataList);
        } catch (ContractException e) {
            throw new GlobalException(Status.FISCO_ERROR.getCode(), e.getMessage());
        }
    }
}
