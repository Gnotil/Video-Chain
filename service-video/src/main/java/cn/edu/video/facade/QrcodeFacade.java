package cn.edu.video.facade;

import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Status;
import cn.edu.core.utils.Constants;
import cn.edu.video.config.QrcodeConfig;
import cn.edu.video.entity.TagPack;
import cn.edu.video.entity.TagRecord;
import cn.edu.video.service.TagPackService;
import cn.edu.video.service.TagRecordService;
import cn.edu.video.utils.UriUtils;
import cn.edu.web.util.JwtUtils;
import cn.hutool.extra.qrcode.QrCodeUtil;
import cn.hutool.extra.qrcode.QrConfig;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletResponse;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Service
@Transactional
@AllArgsConstructor
public class QrcodeFacade {

    private final QrcodeConfig qrcodeConfig;
    private final TagPackService tagPackService;
    private final TagRecordService tagRecordService;

    public boolean generate(Long packId, int count) {
        List<TagRecord> recordList = new ArrayList<>();
        while (count-- > 0) {
            TagRecord record = new TagRecord();
            record.setPackId(packId);
            record.setCode(UUID.randomUUID().toString().toLowerCase().replaceAll("-", ""));
            record.setStatus(true);
            recordList.add(record);
        }
        return tagRecordService.saveBatch(recordList, Constants.BATCH_SIZE);
    }

    public void getPackText(HttpServletResponse response, Long id) throws IOException {
        List<QrcodeItem> itemList = getPackQrcode(id);
        String fileName = URLEncoder.encode("文字码包_" + id, "UTF-8");
        response.setCharacterEncoding("utf-8");
        response.setContentType("application/vnd.ms-excel");
        response.setHeader("Content-disposition", "attachment; filename=" + fileName + ".xlsx");
        EasyExcel.write(response.getOutputStream(), QrcodeItem.class).sheet(id.toString()).doWrite(itemList);
    }

    public void getPackImage(HttpServletResponse response, Long id) throws IOException {
        QrConfig qrConfig = new QrConfig();
        qrConfig.setWidth(100);
        qrConfig.setHeight(100);
        String format = "png";
        String fileName = URLEncoder.encode("图片码包_" + id, "UTF-8");
        response.setContentType("application/zip");
        response.setHeader("Content-disposition", "attachment; filename=" + fileName + ".zip");
        OutputStream outputStream = response.getOutputStream();
        ZipOutputStream zipOutputStream = new ZipOutputStream(outputStream);
        List<QrcodeItem> itemList = getPackQrcode(id);
        for (QrcodeItem item : itemList) {
            BufferedImage image = QrCodeUtil.generate(item.getQrcode(), qrConfig);
            ZipEntry entry = new ZipEntry(item.getCode() + "." + format);
            zipOutputStream.putNextEntry(entry);
            ImageIO.write(image, format, zipOutputStream);
            zipOutputStream.flush();
        }
        zipOutputStream.close();
        outputStream.flush();
        outputStream.close();
    }

    public List<QrcodeItem> getPackQrcode(Long id) {
        TagPack pack = tagPackService.getOne(Wrappers.<TagPack>lambdaQuery()
                .eq(TagPack::getId, id)
                .eq(TagPack::getCompanyId, JwtUtils.getCompanyId()) // 限制企业
                .eq(TagPack::getStatus, true)); // 可用状态
        if (pack == null) {
            throw new GlobalException(Status.PACK_NOT_FOUND);
        }
        List<TagRecord> list = tagRecordService.list(Wrappers.<TagRecord>lambdaQuery()
                .eq(TagRecord::getPackId, id)
                .eq(TagRecord::getStatus, true)); // 可用状态
        List<QrcodeItem> itemList = new ArrayList<>();
        for (TagRecord record : list) {
            QrcodeItem item = new QrcodeItem();
            item.setId(record.getId());
            item.setVideoId(pack.getVideoId());
            String qrcode = UriUtils.getQrcode(qrcodeConfig.getHost(), record.getCode());
            item.setQrcode(qrcode);
            item.setCode(record.getCode());
            itemList.add(item);
        }
        return itemList;
    }

    @Data
    public static class QrcodeItem {
        @ColumnWidth(10)
        @ExcelProperty(index = 0, value = "序号")
        private Long id;
        @ColumnWidth(20)
        @ExcelProperty(index = 1, value = "视频ID")
        private Long videoId;
        @ColumnWidth(30)
        @ExcelProperty(index = 2, value = "溯源码")
        private String code;
        @ColumnWidth(80)
        @ExcelProperty(index = 3, value = "二维码")
        private String qrcode;
    }
}
