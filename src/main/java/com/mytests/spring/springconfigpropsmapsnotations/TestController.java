package com.mytests.spring.springconfigpropsmapsnotations;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/")
public class TestController {

    private final MyProperties myProperties;

    public TestController(MyProperties myProperties) {
        this.myProperties = myProperties;
    }

    @GetMapping("/mapOfPojoStrings")
    public String test1() {
        String rez =
                        myProperties.getPojoMap().get("key0").getStr() + ", " +
                        myProperties.getPojoMap().get("key1").getStr() + ", " +
                        myProperties.getPojoMap().get("key2").getStr() + ", " +
                        myProperties.getPojoMap().get("key3/foo").getStr() + ", " +
                        myProperties.getPojoMap().get("\"key4\"").getStr() +
                        myProperties.getPojoMap().get("key5").getStr() +
                        myProperties.getPojoMap().get("key6/foo").getStr() +
                        " ";
        return rez;
    }
    @GetMapping("/mapOfPojoMaps")
    public String test2() {
        String rez =
                myProperties.getPojoMap().get("key7").getStringMap().get("key7") + ", " +
                myProperties.getPojoMap().get("key8").getStringMap().get("key9") + ", " +
                myProperties.getPojoMap().get("key10").getStringMap().get("key11") + ", " +
                myProperties.getPojoMap().get("key12").getStringMap().get("key13") +
                        " ";
        return rez;
    }

    @GetMapping("/mapOfStrings")
    public String test3() {
        String rez =
                myProperties.getInner().getStringMap().get("key0") + ", " +
                myProperties.getInner().getStringMap().get("key1") + ", " +
                myProperties.getInner().getStringMap().get("key2") + ", " +
                myProperties.getInner().getStringMap().get("key3") + ", " +
                myProperties.getInner().getStringMap().get("key4") + ", " +
                myProperties.getInner().getStringMap().get("key5") +
                        " ";
        return rez;
    }
    @GetMapping("/mapOfEnums")
    public String test4() {
        String rez =
                myProperties.getEnumStringMap().get(MyEnum.SLASH) + ", " +
                myProperties.getEnumStringMap().get(MyEnum.ERROR_1) + ", " +
                myProperties.getEnumStringMap().get(MyEnum.OK) + ", " +
                myProperties.getEnumStringMap().get(MyEnum.CPP) +
                        " ";
        return rez;
    }

    @GetMapping("/mapOfMediatype")
    public String test5() {
        String rez =
                myProperties.getMediaTypeMap().get(MediaType.APPLICATION_JSON) + ", " +
                myProperties.getMediaTypeMap().get(MediaType.APPLICATION_XML) +
                        " ";
        return rez;
    }
}
