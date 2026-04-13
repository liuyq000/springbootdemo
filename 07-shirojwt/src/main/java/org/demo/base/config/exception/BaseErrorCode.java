package org.demo.base.config.exception;

/**
 * 错误码对象
 *
 *
 */
public class BaseErrorCode {
    private BaseErrorCode() {
    }

    /**
     * 定义规则 ERROR_CODE_错误类型_0000（）
     * 错误类型 AL-数值 AC-权限控制 DC-信息滥缺  CE-非法内容 TM-时间  BL-业务逻辑
     * 错误定义需增加注释  YALY00011001  (Y AL Y0001 1001)
     *
     *
     */




    public static final String RANDOM_ERROR = "000000000000";

    /**********************************************************
     *AL-数量
     *
     * */

    /** {0}的数量必须为{1} */
    public static final String ERROR_CODE_AL_0000 = "YALY00011001";


}
