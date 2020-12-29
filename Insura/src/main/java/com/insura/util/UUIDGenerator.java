package com.insura.util;

import java.util.UUID;

public class UUIDGenerator {

	public static String gernerateUid() {
		return UUID.randomUUID().toString();
	}
}
