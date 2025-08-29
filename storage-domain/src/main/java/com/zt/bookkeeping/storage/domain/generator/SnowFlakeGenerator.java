package com.zt.bookkeeping.storage.domain.generator;

public interface SnowFlakeGenerator {
    String nextId(String businessType);
}
