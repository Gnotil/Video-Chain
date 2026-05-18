package cn.edu.video.service.impl;

import cn.edu.video.entity.Video;
import cn.edu.video.mapper.VideoMapper;
import cn.edu.video.service.VideoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class VideoServiceImpl extends ServiceImpl<VideoMapper, Video> implements VideoService {

}
