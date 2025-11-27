package com.cmt.aiagent.core.parser;


public interface CodeParser<T> {
    T parseCode(String codeContent);
}
