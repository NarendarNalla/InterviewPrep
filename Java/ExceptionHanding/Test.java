import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

//Create Custom Exception
@Component
public class InSufficientAccountBalance extends RuntimeException {

    InSufficientAccountBalance(String message) {
        super(message);
    }
}

@Service
public class UserService {
    public Long getUserAvailableBalance(Long userId) {
        // implementation
        return 0L;
    }
}

@Component
public class BankProvider {

    @Autowired
    private UserService userService;

    public String withdraw(Integer amount, Long userId) {
        Long availableBalance = userService.getUserAvailableBalance(userId);
        if (amount > availableBalance) {
            throw new InSufficientAccountBalance(
                    "Insufficient balance , Current available balance is : " + availableBalance);
        }
        //complete the transactiona nd update the user available balance after deduction
    }


    //Try with Resources
    public void test()
    {
        try(BufferedReader bf = new BufferedReader(new FileReader("filename.txt")))
        {
            bf.readLine();
        }
        catch(IOException ex)
        {
            System.out.println(ex.getMessage());
        }
        finally
        {
            System.out.println("Finally Executed");
        }
    }

}


//Implement Global exception hanlder in Spring boot
// and additonalyy extends the library API response handler where we can get the already structrued template methods to capture and return the responses
@RestControllerAdvice
public class GlobalAPIExceptionHandler
{

    @ExceptionHandler(InSufficientAccountBalance.class)
    public ApiErrorResponse inSufficient(InSufficientAccountBalance ex)
    {

    }
}