package com.hesias.utils;

import com.hesias.data.BookDataManager;

public class InjectorConfig {
    public InjectorConfig () {
        Injector.register("IBookDataManager", new BookDataManager());
    }
}
