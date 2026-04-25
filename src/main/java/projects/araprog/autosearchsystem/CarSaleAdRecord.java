package projects.araprog.autosearchsystem;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record CarSaleAdRecord(
    Long ID,
    String AdName,
    String AdSenderName,
    String AdSenderPhone,
    String AdSenderEmail,
    LocalDateTime AdCheckTime,
    LocalDate AdCreateTime,
    String price,
    String description,
    CarRecord carRecord,
    CarSaleAdStatus adStatus
)
{
    
}
