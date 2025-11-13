package se.sprinto.hakan.adventuregame.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import se.sprinto.hakan.adventuregame.dao.StatisticsDao;
import se.sprinto.hakan.adventuregame.model.Statistics;

import java.util.ArrayList;
import java.util.List;
@ExtendWith(MockitoExtension.class)
public class MockStatisticsServiceTest {


    @Mock
    StatisticsDao fileStatisticsDao;
    @InjectMocks
    StatisticsService statisticsService;
    List<Statistics> statistics = new ArrayList<>(List.of(
            new Statistics("Martin", 110),
            new Statistics("Yunus", 120),
            new Statistics("Anwar", 150)
    ));


    @Test
    public void testGetSortedStatistics(){
        Mockito.when(fileStatisticsDao.loadAll()).thenReturn(statistics);
        List<Statistics> result = statisticsService.getSortedStatistics();

        Assertions.assertEquals(150, result.getFirst().getScore());
    }
}
