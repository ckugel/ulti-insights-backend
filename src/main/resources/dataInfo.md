# Event database
Header: "","Year","Tournament","Quarter","Year2","Tier","Multiplier","Finish.Position","Team","Player","Stat","Share","Rank.Value"

# Roster database
Header: Player,Team,Year,Division,Gender

## Explanation
This table has far more players overall than the event database. Also it should be noted the type of relationship between players in the roster and the event. There may be players, like Caleb Kugel, who have entries in the roster database but have none in the event database. This player may appear on teams with other players who have data from the event database. Conversely there are some entries where the player has no entries in the roster database but do in the event. Ultimately we want the user to interact via interactions rooted from the roster database.
