package cn.selibert.dataProcessor.exception;

public class ElasticsearchException extends RuntimeException{
    public ElasticsearchException(String message) {
        super(message);
    }
}
