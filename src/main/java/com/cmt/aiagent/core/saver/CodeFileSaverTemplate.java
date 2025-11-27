package com.cmt.aiagent.core.saver;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.cmt.aiagent.constant.AppConstant;
import com.cmt.aiagent.exception.BusinessException;
import com.cmt.aiagent.exception.ErrorCode;
import com.cmt.aiagent.model.enums.CodeGenTypeEnum;

import java.io.File;
import java.nio.charset.StandardCharsets;

/**
 * 抽象代码文件保存器 - 模板方法模式
 * @param <T>
 */
public abstract class CodeFileSaverTemplate<T> {

    // 文件保存的根目录
    private static final String FILE_SAVE_ROOT_DIR = AppConstant.CODE_OUTPUT_ROOT_DIR;

    // 模板方法，保存代码的标准流程
    public final File saveCode(T result, Long appId){
        // 1. 校验输入
        validateInput(result);
        // 2. 构建唯一目录
        String baseDirPath = buildUniqueDir(appId);
        // 3. 保存文件（具体实现交给子类）
        saveFiles(result, baseDirPath);
        // 4. 返回文件目录对象
        return new File(baseDirPath);
    }

    // 保存单个文件
    public final void writeToFile(String dirPath, String filename, String content) {
        if(StrUtil.isNotBlank(content)){
            String filePath = dirPath + File.separator + filename;
            FileUtil.writeString(content, filePath, StandardCharsets.UTF_8);
        }
    }

    // 验证输入参数，可由子类覆盖
    protected void validateInput(T result) {
        if(result == null) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "代码不能为空");
        }
    }

    // 构建文件的唯一路径：tmp/code_output/bizType_雪花ID
    // 返回目录路径
    protected String buildUniqueDir(Long appId) {
        if(appId == null){
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "appId不能为空");
        }
        String codeType = getCodeType().getValue();
        String uniqueDirName = StrUtil.format("{}_{}", codeType, appId);
        String dirPath = FILE_SAVE_ROOT_DIR + File.separator + uniqueDirName;
        FileUtil.mkdir(dirPath);
        return dirPath;
    }


    // 保存文件，具体实现交给子类
    protected abstract void saveFiles(T result, String baseDirPath);

    // 获取代码生成类型
    protected abstract CodeGenTypeEnum getCodeType();
}
