pragma solidity ^0.4.25;
pragma experimental ABIEncoderV2;

import "./Authentication.sol";

contract VideoRepository is Authentication {
    // 视频属性
    struct VideoData {
        bytes32 hash;
        string cid;
        address addr;
        uint timestamp;
    }
    // 视频子属性
    struct VideoSubData {
        bytes32 hash;
        string cid;
        address addr;
        uint timestamp;
    }
    uint64 _videoId; // 视频编号
    string _videoCid; // 视频IPFS地址
    VideoData _videoData; // 视频属性
    VideoSubData[] _videoSubDataList; // 视频子属性列表
    uint8 _dataLen; // 视频子属性列表的长度

    constructor(uint64 videoId, string videoCid) public {
        _videoId = videoId;
        _videoCid = videoCid;
        _dataLen = 0;
    }

    // 设置视频属性
    function setVideoData(bytes32 hash, string cid) public auth {
         _videoData = VideoData({hash: hash, cid: cid, addr: tx.origin, timestamp: now});
    }

    // 添加视频子属性
    function addVideoSubData(bytes32 hash, string cid) public auth {
        _videoSubDataList.push(VideoSubData({hash: hash, cid: cid, addr: tx.origin, timestamp: now}));
        _dataLen++;
    }

    // 获取视频
    function getVideo() public view returns (string) {
        return (_videoCid);
    }

    // 获取视频属性
    function getVideoData() public view returns (bytes32, string, address, uint) {
        return (_videoData.hash, _videoData.cid, _videoData.addr, _videoData.timestamp);
    }

    // 获取视频子属性
    function getVideoSubData() public view returns (uint8, bytes32[], string[], address[], uint[]) {
        bytes32[] memory hash = new bytes32[](_dataLen);
        string[] memory cid = new string[](_dataLen);
        address[] memory addr = new address[](_dataLen);
        uint[] memory timestamp = new uint[](_dataLen);
        for(uint i = 0; i < _dataLen; i++) {
            VideoSubData storage data = _videoSubDataList[i];
            hash[i] = data.hash;
            cid[i] = data.cid;
            addr[i] = data.addr;
            timestamp[i] = data.timestamp;
        }
        return (_dataLen, hash, cid, addr, timestamp);
    }
}