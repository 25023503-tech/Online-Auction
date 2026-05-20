package TestCase.Modeltest;
import Model.User.Player;
import Model.User.UserInformation;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PlayerTest {
    @Test
    public void test(){
        UserInformation info = new UserInformation("12A12", "0111111111", "Nguuyen@", "Nguyen Khoi Nguyen");
        Player player = new Player("Nguyen", info, "12334", "123", 1000);
        player.setPlayerBalance(100);
        assertEquals(100,player.getPlayerBalance());
    }
    @Test
    public void test2(){
        UserInformation info = new UserInformation("12A12", "0111111111", "Nguuyen@", "Nguyen Khoi Nguyen");
        Player player = new Player("Nguyen", info, "12334", "123", 1000);
        player.setPlayerBalance(0);
        assertEquals(0,player.getPlayerBalance());
    }
    @Test
    public void test3(){
        UserInformation info = new UserInformation("12A12", "0111111111", "Nguuyen@", "Nguyen Khoi Nguyen");
        Player player = new Player("Nguyen", info, "12334", "123", 1000);
        assertEquals(1000,player.getPlayerBalance());
    }

    @Test
    public void test4(){
        UserInformation info = new UserInformation("12A12", "0111111111", "Nguuyen@", "Nguyen Khoi Nguyen");
        Player player = new Player("Nguyen", info, "12334", "123", 1000);
        assertThrows(IllegalArgumentException.class, ()-> player.setPlayerBalance(-100));
    }
}
