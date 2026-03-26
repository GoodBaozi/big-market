package cn.LuSenbao.types.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author LuSenbao
 * @description:
 * @date 2026/3/26 17:05
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Response <T> implements Serializable {
    private String code;
    private String info;
    private T data;
}
