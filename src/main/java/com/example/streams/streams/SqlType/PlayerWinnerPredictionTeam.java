package com.example.streams.streams.SqlType;

import java.util.*;
import java.util.stream.Collectors;

public class PlayerWinnerPredictionTeam {

    public static void main(String[] args) {
        Players player=new Players();
        List<Players> playerss=player.getPlayers();

        Map<String,Long> winTeam=playerss.stream().
                collect(Collectors.groupingBy(Players::getTeamName,
                        Collectors.summingLong(Players::getScore)));

        Optional<Long> maxScore=winTeam.entrySet().stream().map(Map.Entry::getValue).max(Long::compareTo);


       winTeam.entrySet().stream().filter(entry->entry.getValue()==maxScore.get()).map(Map.Entry::getKey).
               forEach(i->System.out.println(i+" won"));

    }
}
