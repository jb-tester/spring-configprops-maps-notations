package com.mytests.spring.springconfigpropsmapsnotations;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.http.MediaType;

import java.util.List;
import java.util.Map;
import java.util.Set;


@ConfigurationProperties(prefix = "my.props")
public class MyProperties {

    private Map<String, InnerPojo> pojoMap;
    private InnerPojo inner;
    private Map<MyEnum, String> enumStringMap;
    private Map<MediaType, String > mediaTypeMap;

    public static class InnerPojo {
        private String str;
        private Set<String> stringSet;
        private Map<String, String> stringMap;

        public String getStr() {
            return str;
        }

        public void setStr(String str) {
            this.str = str;
        }

        public Set<String> getStringSet() {
            return stringSet;
        }

        public void setStringSet(Set<String> stringSet) {
            this.stringSet = stringSet;
        }

        public Map<String, String> getStringMap() {
            return stringMap;
        }

        public void setStringMap(Map<String, String> stringMap) {
            this.stringMap = stringMap;
        }

        }


    public Map<String, InnerPojo> getPojoMap() {
        return pojoMap;
    }

    public void setPojoMap(Map<String, InnerPojo> pojoMap) {
        this.pojoMap = pojoMap;
    }

    public InnerPojo getInner() {
        return inner;
    }

    public void setInner(InnerPojo inner) {
        this.inner = inner;
    }

    public Map<MyEnum, String> getEnumStringMap() {
        return enumStringMap;
    }

    public void setEnumStringMap(Map<MyEnum, String> enumStringMap) {
        this.enumStringMap = enumStringMap;
    }

    public Map<MediaType, String> getMediaTypeMap() {
        return mediaTypeMap;
    }

    public void setMediaTypeMap(Map<MediaType, String> mediaTypeMap) {
        this.mediaTypeMap = mediaTypeMap;
    }
}
