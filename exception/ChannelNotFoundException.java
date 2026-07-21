package in.personal.exception;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


public class ChannelNotFoundException extends RuntimeException {
    private String errorMessage ;

    public ChannelNotFoundException(String errorMessage){
        this.errorMessage =errorMessage ;
    }
}
