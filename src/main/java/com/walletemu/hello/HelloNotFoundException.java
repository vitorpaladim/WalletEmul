package com.walletemu.hello;

import java.util.UUID;

public class HelloNotFoundException extends RuntimeException {

    public HelloNotFoundException(UUID id) {
        super("registro não encontrado: " + id);

    }


}
