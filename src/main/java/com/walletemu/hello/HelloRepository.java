package com.walletemu.hello;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface HelloRepository extends JpaRepository<Hello, UUID> {




}
