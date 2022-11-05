package com.moyang.commons.async;

import java.util.concurrent.Callable;

/**
 * @Description:
 * @author: moyang
 * @date: 2022/11/4 21:51
 */
public  interface MoCall<V> extends Callable<V> {


    @Override
    public abstract V call() throws Exception;

}
