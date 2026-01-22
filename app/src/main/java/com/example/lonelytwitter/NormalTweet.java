package com.example.lonelytwitter;
import java.util.Date;
public class NormalTweet extends Tweet{
    public NormalTweet(String message)
    {
        super(message);
    }
    public NormalTweet(Date date, String message)
    {
        super(message,date);
    }
    public Boolean isImportant()
    {
        return Boolean.FALSE;
    }

}
