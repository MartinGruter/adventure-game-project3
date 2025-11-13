package se.sprinto.hakan.adventuregame.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.dao.FakeFileStatisticsDao;
import se.sprinto.hakan.adventuregame.dao.StatisticsDao;
import se.sprinto.hakan.adventuregame.model.Statistics;

import java.util.List;

public class StatisticsServiceTest {

    @Test
    public void testGetSortedStatistics(){
        StatisticsDao fakeFileStatisticsDao = new FakeFileStatisticsDao();
        StatisticsService statisticsService = new StatisticsService(fakeFileStatisticsDao);

        List<Statistics> result = statisticsService.getSortedStatistics();

        Assertions.assertEquals(150,result.getFirst().getScore());

    }
}
