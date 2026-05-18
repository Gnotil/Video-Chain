pragma solidity ^0.4.25;
pragma experimental ABIEncoderV2;

import "./Authentication.sol";
import "./VideoRepository.sol";

contract VideoFactory {
    struct Video {
        bool valid;
        VideoRepository repo;
    }
    mapping(uint64=>Video) public _videos;
    event VideoCreate(uint64 videoId, string videoCid);
    event VideoSetData(uint64 videoId, bytes32 hash);
    event VideoAddSubData(uint64 videoId, bytes32 hash);

    // 创建视频
    function createVideo(uint64 videoId, string videoCid) public {
        require(!_videos[videoId].valid, "视频编号已存在");
        VideoRepository repo = new VideoRepository(videoId, videoCid);
        _videos[videoId].valid = true;
        _videos[videoId].repo = repo;
        emit VideoCreate(videoId, videoCid);
    }

    // 设置视频信息
    function setVideoData(uint64 videoId, bytes32 hash, string cid) public {
        VideoRepository repo = getVideoRepo(videoId);
        repo.setVideoData(hash, cid);
        emit VideoSetData(videoId, hash);
    }

    // 添加视频子信息
    function addVideoSubData(uint64 videoId, bytes32 hash, string cid) public {
        VideoRepository repo = getVideoRepo(videoId);
        repo.addVideoSubData(hash, cid);
        emit VideoAddSubData(videoId, hash);
    }

    // 获取视频合约
    function getVideoRepo(uint64 videoId) private view returns(VideoRepository) {
        Video video = _videos[videoId];
        require(video.valid, "查询视频编号不存在");
        return video.repo;
    }

    // 获取视频
    function getVideo(uint64 videoId) public view returns (string) {
        VideoRepository repo = getVideoRepo(videoId);
        return repo.getVideo();
    }

    // 获取视频信息
    function getVideoData(uint64 videoId) public view returns (bytes32, string, address, uint) {
        VideoRepository repo = getVideoRepo(videoId);
        return repo.getVideoData();
    }

    // 获取视频子信息
    function getVideoSubData(uint64 videoId) public view returns (uint8, bytes32[], string[], address[], uint[]) {
        VideoRepository repo = getVideoRepo(videoId);
        return repo.getVideoSubData();
    }
}