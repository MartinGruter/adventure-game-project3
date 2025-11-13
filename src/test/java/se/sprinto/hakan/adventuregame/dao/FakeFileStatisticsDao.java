package se.sprinto.hakan.adventuregame.dao;

import se.sprinto.hakan.adventuregame.model.Statistics;

import java.util.ArrayList;
import java.util.List;


public class FakeFileStatisticsDao implements StatisticsDao {


    @Override
    public void save(Statistics stat){

    }

    @Override
    public List<Statistics> loadAll(){
        List<Statistics> statistics = new ArrayList<>();
        statistics.add(new Statistics("Martin", 110));
        statistics.add(new Statistics("Yunus", 120));
        statistics.add(new Statistics("Anwar", 150));
        return statistics;
    }
}
