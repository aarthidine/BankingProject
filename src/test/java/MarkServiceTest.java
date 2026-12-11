import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
@ExtendWith(MockitoExtension.class)
class MarkServiceTest{
    @Mock
    MarkRepository repo;
    @InjectMocks
    MarkService  service ;
    @Test
    void studentPass() {
        when(repo.getmark(anyInt())).thenThrow(new RuntimeException("db down "));
        assertThrows( Exception.class,()->service.pass(2));
        verify(repo).getmark(2);
    }
}

