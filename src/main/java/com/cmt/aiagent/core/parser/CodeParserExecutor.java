package com.cmt.aiagent.core.parser;

import com.cmt.aiagent.exception.BusinessException;
import com.cmt.aiagent.exception.ErrorCode;
import com.cmt.aiagent.model.enums.CodeGenTypeEnum;

// 代码解析执行器，根据代码生成类型执行相应的解析器
public class CodeParserExecutor {

    private static final HtmlCodeParser htmlCodeParser = new HtmlCodeParser();

    private static final MultiFileCodeParser multiFileCodeParser = new MultiFileCodeParser();

    /**
     * 根据代码内容执行相应的解析器
     * @param codeContent 代码内容
     * @param codeGenType 代码生成类型
     * @return 解析结果
     */
    public static Object executeParser(String codeContent, CodeGenTypeEnum codeGenType) {
        return switch (codeGenType) {
            case HTML -> htmlCodeParser.parseCode(codeContent);
            case MULTI_FILE -> multiFileCodeParser.parseCode(codeContent);
            default -> throw new BusinessException(ErrorCode.SYSTEM_ERROR, "不支持的代码生成类型");
        };
    }
}
