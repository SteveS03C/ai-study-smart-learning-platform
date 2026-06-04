package com.study.kgraph.service;

import java.io.File;
//定义语音转写服务规范
public interface SpeechService {
    String transcribe(File audioFile) throws Exception;
}

