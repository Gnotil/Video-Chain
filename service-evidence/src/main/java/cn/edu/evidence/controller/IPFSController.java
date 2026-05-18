package cn.edu.evidence.controller;

import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Result;
import cn.edu.core.base.Status;
import cn.edu.core.utils.Constants;
import cn.edu.ipfs.components.IPFSService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;

@Api(tags = "【IPFS存储服务】")
@RestController
@RequestMapping(Constants.API + "/ipfs")
@AllArgsConstructor
public class IPFSController {

    private final IPFSService ipfsService;

    @ApiOperation("上传文件")
    @PostMapping("")
    public Result<String> upload(@RequestParam("file") MultipartFile file) {
        try {
            String cid = ipfsService.addFile(file.getBytes());
            return Result.success(cid);
        } catch (IOException e) {
            throw new GlobalException(Status.FILE_UPLOAD_ERROR);
        }
    }

    @ApiOperation("下载文件")
    @GetMapping("/{cid}")
    public void download(@PathVariable("cid") String cid, HttpServletResponse response) {
        try {
            byte[] content = ipfsService.catFile(cid);
            OutputStream stream = response.getOutputStream();
            stream.write(content);
            stream.flush();
            stream.close();
        } catch (IOException e) {
            throw new GlobalException(Status.FILE_DOWNLOAD_ERROR);
        }
    }

    @ApiOperation("上传文件")
    @PostMapping("/upload")
    public Result<String> upload(@RequestParam("content") String content) {
        try {
            String cid = ipfsService.addFile(content.getBytes());
            return Result.success(cid);
        } catch (IOException e) {
            throw new GlobalException(Status.FILE_UPLOAD_ERROR);
        }
    }

    @ApiOperation("下载文件")
    @GetMapping("/download/{cid}")
    public Result<String> download(@PathVariable("cid") String cid) {
        try {
            byte[] content = ipfsService.catFile(cid);
            return Result.success(new String(content));
        } catch (IOException e) {
            throw new GlobalException(Status.FILE_DOWNLOAD_ERROR);
        }
    }

    @ApiOperation("获取IPFS网关")
    @GetMapping("/gateway")
    public Result<String> gateway() {
        return Result.success(ipfsService.getGateway());
    }
}
