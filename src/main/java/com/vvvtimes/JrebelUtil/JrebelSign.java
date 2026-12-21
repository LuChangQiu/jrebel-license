package com.vvvtimes.JrebelUtil;

import org.apache.commons.lang3.StringUtils;

public class JrebelSign {
    /**
     * 服务端随机数,如果要自己生成，务必将其写到json的serverRandomness中
     */
    public static final String SERVER_RANDOMNESS = "H2ulzLlh7E0=";

    private String signature;

    public void toLeaseCreateJson(String clientRandomness, String guid, boolean offline, String validFrom, String validUntil) {
        String installationGuidString = guid;
        String s2;
        if (offline) {
            s2 = StringUtils.join((Object[]) new String[]{clientRandomness, SERVER_RANDOMNESS, installationGuidString, String.valueOf(offline), validFrom, validUntil}, ';');
        } else {
            s2 = StringUtils.join((Object[]) new String[]{clientRandomness, SERVER_RANDOMNESS, installationGuidString, String.valueOf(offline)}, ';');
        }
        System.out.println(s2);
        this.signature = sign(s2);
    }

    /**
     * JRebel 更新租约（POST /jrebel/leases/{id}）时校验的签名为 "guid;serverRandomness"
     */
    public void toLeaseUpdateJson(String guid) {
        String s2 = StringUtils.join(new String[]{guid, SERVER_RANDOMNESS}, ';');
        this.signature = sign(s2);
    }

    private String sign(String content) {
        final byte[] a2 = LicenseServer2ToJRebelPrivateKey.a(content.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        return ByteUtil.a(a2);
    }

    public String getSignature() {
        return signature;
    }

}
