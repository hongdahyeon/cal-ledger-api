package com.dahyun.calledger.common.config;

import lombok.extern.slf4j.Slf4j;
import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;

@Slf4j
public class JasyptConfigTest {

    public static void main(String[] args){

        String toEncryptString = "sa";

        StandardPBEStringEncryptor encryptor = new StandardPBEStringEncryptor();
        encryptor.setAlgorithm("PBEWithMD5AndDES");
        encryptor.setPassword("dahyunhonghonghonghong");  // (1)
        String dbEncrypt = encryptor.encrypt(toEncryptString); // (2)
        log.info("dbEncrypt : {}", dbEncrypt); // 암호화값
        String dbDecrypy = encryptor.decrypt(dbEncrypt);
        log.info("dbDecrypy : {}", dbDecrypy); // 복호화값
    }
}
