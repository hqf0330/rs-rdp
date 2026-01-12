package com.rs.rdp.module.develop.enums;

import com.rs.rdp.framework.common.exception.ErrorCode;

/**
 * Develop 模块错误码枚举类
 * <p>
 * develop 模块，使用 1-020-000-000 段
 */
public interface ErrorCodeConstants {

    // ==================== 通用错误 1-020-000-000 ====================
    ErrorCode JARVIS_REQUEST_FAILED = new ErrorCode(1_020_000_001, "调度系统请求失败: {}");

    // ==================== 数据源 1-020-001-000 ====================
    ErrorCode DATASOURCE_NOT_EXISTS = new ErrorCode(1_020_001_001, "数据源不存在");
    ErrorCode DATASOURCE_NAME_DUPLICATE = new ErrorCode(1_020_001_002, "数据源名称已存在");
    ErrorCode DATASOURCE_CONNECTION_FAILED = new ErrorCode(1_020_001_003, "数据源连接测试失败");
    ErrorCode DATASOURCE_HAS_SCRIPT_USING = new ErrorCode(1_020_001_004, "数据源已被脚本使用，无法删除");

    // ==================== 脚本 1-020-002-000 ====================
    ErrorCode SCRIPT_NOT_EXISTS = new ErrorCode(1_020_002_001, "脚本不存在");
    ErrorCode SCRIPT_NAME_DUPLICATE = new ErrorCode(1_020_002_002, "脚本名称已存在");
    ErrorCode SCRIPT_CONTENT_EMPTY = new ErrorCode(1_020_002_003, "脚本内容不能为空");
    ErrorCode SCRIPT_STATUS_NOT_ALLOW = new ErrorCode(1_020_002_004, "脚本状态不允许此操作");

    // ==================== 调度 1-020-003-000 ====================
    ErrorCode SCHEDULE_NOT_EXISTS = new ErrorCode(1_020_003_001, "调度配置不存在");
    ErrorCode SCHEDULE_CRON_INVALID = new ErrorCode(1_020_003_002, "Cron 表达式无效");
    ErrorCode SCHEDULE_DEPEND_CYCLE = new ErrorCode(1_020_003_003, "存在循环依赖");

    // ==================== 执行 1-020-004-000 ====================
    ErrorCode EXECUTION_NOT_EXISTS = new ErrorCode(1_020_004_001, "执行记录不存在");
    ErrorCode EXECUTION_RUNNING = new ErrorCode(1_020_004_002, "任务正在执行中");

}
