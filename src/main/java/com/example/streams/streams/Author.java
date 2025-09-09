package com.example.streams.streams;

public class Author {

    private Integer auid;
    private String authorName;
    private Integer authorAge;

    public Author(Integer auid, String authorName, Integer authorAge) {
        this.auid = auid;
        this.authorName = authorName;
        this.authorAge = authorAge;
    }

    @Override
    public String toString() {
        return "Author{" +
                "auid=" + auid +
                ", authorName='" + authorName + '\'' +
                ", authorAge=" + authorAge +
                '}';
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public Integer getAuid() {
        return auid;
    }

    public void setAuid(Integer auid) {
        this.auid = auid;
    }

    public Integer getAuthorAge() {
        return authorAge;
    }

    public void setAuthorAge(Integer authorAge) {
        this.authorAge = authorAge;
    }
}
