package model;

import java.time.LocalDate;
 
public class Alert {
 
    private String message;
    private LocalDate date;
    private AlertType type;
    private boolean isRead;
    private Transaction relatedTransaction;
    private ReviewStatus reviewStatus;
 
    public Alert(String message, AlertType type) {
 
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty");
        }
 
        if (type == null) {
            throw new IllegalArgumentException("Alert type cannot be null");
        }
 
        this.message = message;
        this.date = LocalDate.now();
        this.type = type;
        this.isRead = false;
        this.relatedTransaction = null;
        this.reviewStatus = null;
    }

    public Alert(String message, AlertType type, Transaction relatedTransaction) {
        this(message, type); // this line calls the 1st constructor , this constructor overloading 
        
        if (type != AlertType.UNUSUAL_TRANSACTION) {
            throw new IllegalArgumentException(
                "Related transaction is only allowed for unusual transaction alerts"
            );
        }
        if (relatedTransaction == null) {
            throw new IllegalArgumentException(
                "Related transaction cannot be null"
            );
        }
        
        this.relatedTransaction = relatedTransaction;
        this.reviewStatus = ReviewStatus.PENDING;
    }
 
    public void markAsRead() {
        isRead = true;
    }
 
    public boolean isRead() {
        return isRead;
    }
 
    public String getMessage() {
        return message;
    }
 
    public LocalDate getDate() {
        return date;
    }
 
    public AlertType getType() {
        return type;
    }

    public Transaction getRelatedTransaction() {
        return relatedTransaction;
    }
    
    public ReviewStatus getReviewStatus() {
        return reviewStatus;
    }
 
    @Override
    public String toString() {
        return "Alert Type: " + type +
               "\nMessage: " + message +
               "\nDate: " + date +
               "\nRead Status: " + isRead;
    }
    public void confirmTransaction() {
        checkIfReviewable();
        reviewStatus = ReviewStatus.CONFIRMED;
    }
    
    public void markAsUnrecognized() {
        checkIfReviewable();
        reviewStatus = ReviewStatus.UNRECOGNIZED;
    }
    
    public void markAsNotSure() {
        checkIfReviewable();
        reviewStatus = ReviewStatus.NOT_SURE;
    }

    private void checkIfReviewable() {
        if (type != AlertType.UNUSUAL_TRANSACTION) {
            throw new IllegalStateException(
                "Only unusual transaction alerts can be reviewed"
            );
        }
    }
}

