package com.cmt.aiagent.ai.model.message;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * AI 响应消息
 */
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class AiResponseMessage extends StreamMessage {

    private String data;

/**
 * 构造函数，用于创建AI响应消息对象
 * @param data AI响应的数据内容
 */
    public AiResponseMessage(String data) {
    // 调用父类构造函数，设置消息类型为AI响应
        super(StreamMessageTypeEnum.AI_RESPONSE.getValue());
    // 设置AI响应的数据内容
        this.data = data;
    }
}