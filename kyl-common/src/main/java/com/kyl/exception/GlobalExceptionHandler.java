package com.kyl.exception;

import cn.hutool.core.util.ObjectUtil;
import com.kyl.base.ResponseResult;
import com.kyl.utils.HttpStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import java.io.FileNotFoundException;
import java.nio.file.AccessDeniedException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BaseException.class)
    public ResponseResult<Object> handleBaseException(BaseException exception) {
        log.error("自定义异常 -> {}", exception.getMessage(), exception);
        return ResponseResult.error(exception.getDefaultMessage());
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseResult<Object> handleMaxUploadSizeExceededException(MaxUploadSizeExceededException exception) {
        log.error("文件上传超过最大限制 -> {}", exception.getMessage(), exception);
        return ResponseResult.error("上传图片大小不能超过5M，格式需为jpg、png、gif");
    }

    @ExceptionHandler(Exception.class)
    public ResponseResult<Object> handleUnknownException(Exception exception) {
        log.error("未知异常 -> ", exception);
        return ResponseResult.error("系统繁忙，请稍后再试");
    }

    @ExceptionHandler(FileNotFoundException.class)
    public ResponseResult<Object> handleFileNotFoundException(FileNotFoundException exception) {
        log.error("文件不存在 -> {}", exception.getMessage(), exception);
        return ResponseResult.error("文件不存在");
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseResult<Object> handleAccessDeniedException(AccessDeniedException exception) {
        log.error("权限不足 -> {}", exception.getMessage(), exception);
        return ResponseResult.error("没有权限访问接口");
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseResult<Object> handleRuntimeException(RuntimeException exception) {
        log.error("运行时异常 -> {}", exception.getMessage(), exception);
        return ResponseResult.error(exception.getMessage());
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseResult<Object> handleDuplicateKeyException(DuplicateKeyException exception) {
        log.error("数据重复 -> {}", exception.getMessage(), exception);
        return ResponseResult.error("操作失败，数据重复");
    }
}
